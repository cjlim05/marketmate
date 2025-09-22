import React, { useState } from 'react';
import './StoreRegister.css'; 
import { useDaumPostcodePopup } from 'react-daum-postcode';
import axios from 'axios';

const StoreRegister = () => {
    const [formData, setFormData] = useState({
        businessNumber: '',
        storeName: '',
        zipcode: '',
        address: '',
        dong: '',
        detail_address: '',
    });

    //JWT 토큰 요청 

    fetch("http://localhost:8080/api/user/profile", { credentials: "include" })
    .then(async res => {
    const data = await res.json().catch(() => null); // JSON 파싱 실패 대비
    if (res.status === 401) {
      // JWT 만료 or 잘못된 토큰
      window.location.href = "http://localhost:5173/login";
      return;
    }

    if (res.status === 404) {
      console.log("유저 없음:", data?.message);
      // 예: 회원가입 페이지로 보내기
      window.location.href = "http://localhost:5173/signup";
      return;
    }

    if (res.ok) {
      if (data.message === "User and Store found") {
        console.log("로그인 성공, 메인 페이지 이동");
        window.location.href = "http://localhost:5173/login";
        return;
      }
    }

    throw new Error("Unexpected response: " + res.status);
  })
  .catch(err => console.error("에러 발생:", err));



    // 확인 메시지 상태 추가
    const [businessCheckMessage, setBusinessCheckMessage] = useState("");

    const handleChange = (e) => {
        const { name, value } = e.target;
        setFormData({
            ...formData,
            [name]: value,
        });
    };

    // 사업자 번호 확인
  
    const businessCheck = async () => {
        const businessNumber = formData.businessNumber.replace(/-/g, '');
        const serviceKey = "WafTeQteRDHhC0OjGanR1F5Bncief0CUOoJ9f5KBH1U%2BR5hvMXGBJjI8ixweu5bv89li5l0PfBE916obxXwG8g%3D%3D";

        try {
            const url = `https://api.odcloud.kr/api/nts-businessman/v1/status?serviceKey=${serviceKey}&returnType=JSON`;

            const response = await axios.post(url, {
                b_no: [businessNumber] // ✅ body 수정
            }, {
                headers: { 'Content-Type': 'application/json' }
            });

            const item = response.data?.data?.[0];

            if (item?.b_stt === "계속사업자") {
                setBusinessCheckMessage(
                <span style={{ color: "green" }}>
                    ✅ 사업자 확인 완료. 업체명을 입력해주세요.
                </span>
            );
            } else {
                formData.businessNumber="";
                setBusinessCheckMessage(
                    <span style={{ color: "red" }}>
                    ❌ 유효하지 않은 사업자 번호입니다.
                </span>
                );
            }

        } catch (error) {
            console.error("API 요청 중 오류 발생:", error.response || error);
            setBusinessCheckMessage("⚠️ 사업자 확인 중 오류가 발생했습니다. 다시 시도해주세요.");
        }
    };





    const open = useDaumPostcodePopup();

    const handleOpen = () => {
        open({
            onComplete: (data) => {
                setFormData(prev => ({
                    ...prev,
                    zipcode: data.zonecode,
                    address: data.address,
                    dong: data.bname || '',
                    detail_address: ''
                }));
            },
        });
    };

    // 제출하기
    const handleSubmit = async (e) => {
        e.preventDefault();

        try {
            const res = await fetch("http://localhost:8080/api/store/register", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json",
                },
                credentials: "include", // ✅ 쿠키(JWT) 포함
                body: JSON.stringify(formData), // formData 그대로 전송
            });

            console.log('등록된 가게 정보:', formData);

            if (res.ok) {
                alert("성공적으로 가입했습니다!");
            } else {
                const errorData = await res.json().catch(() => null);
                alert("다시 시도해주세요! " + (errorData?.message || ""));
            }
        } catch (err) {
            console.error("서버 요청 중 오류 발생:", err);
            alert("서버 요청 중 오류가 발생했습니다.");
        }
    };


    return (
        <div className="store-register-container">
            <form className="store-register-form" onSubmit={handleSubmit}>
                <h2>가게 등록</h2>

                {/* 사업자번호 */}
                <div className="form-group">
                    <label>사업자번호</label>
                    <div className='bussines-wrapper'>
                        <input
                            type="text"
                            name="businessNumber"
                            value={formData.businessNumber}
                            onChange={handleChange}
                            placeholder="사업자번호 입력"
                            required
                        />
                        <button type="button" className='bussinesbtn' onClick={businessCheck}>
                            사업자번호 확인
                        </button>
                    </div>
                    {/* 여기서 메시지 출력 */}
                    {businessCheckMessage && (
                        <p className="business-check-message">{businessCheckMessage}</p>
                    )}
                </div>

                {/* 가게 이름 */}
                <div className="form-group">
                    <label>가게 이름</label>
                    <input
                        type="text"
                        name="storeName"
                        value={formData.storeName}
                        onChange={handleChange}
                        placeholder="가게 이름 입력"
                        required
                    />
                </div>

                {/* 우편번호 */}
                <div className="form-group">
                    <label>우편번호</label>
                    <div className='adress-wrapper'>
                        <input
                            type="text"
                            name="zipcode"
                            value={formData.zipcode}
                            placeholder="우편번호를 입력하세요"
                            disabled
                        />
                        <button type="button" className='addressbtn' onClick={handleOpen}>
                            주소검색하기
                        </button>
                    </div>
                </div>

                {/* 주소 */}
                <div className="form-group">
                    <label>주소</label>
                    <input
                        type="text"
                        name="address"
                        value={formData.address}
                        placeholder="주소 입력"
                        disabled
                    />
                </div>

                {/* 동 */}
                <div className="form-group">
                    <label>동</label>
                    <input
                        type="text"
                        name="dong"
                        value={formData.dong}
                        placeholder="동"
                        disabled
                    />
                </div>

                {/* 상세주소 */}
                <div className="form-group">
                    <label>상세주소</label>
                    <input
                        type="text"
                        name="detail_address"
                        value={formData.detail_address}
                        onChange={handleChange}
                        placeholder="상세주소 입력"
                    />
                </div>

                <button type="submit" className='submit'>등록</button>
            </form>
        </div>
    );
};

export default StoreRegister;
