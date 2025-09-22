import React from 'react';
import './Login.css';

const Login = () => {
    // 카카오 로그인
    const kakao_login = () => {
        // const CLIENT_ID = ;
        // const REDIRECT_URI=
        
    };

    // 네이버 로그인
    const Naver_login = () => {
        // 1. 네이버 인증 요청 URL 생성
        // 필수 파라미터: client_id, redirect_uri, response_type(네이버에서 가져와야함)
        // 선택 파라미터: state, auth_type, inapp_view
        const CLIENT_ID = import.meta.env.VITE_NAVER_CLIENT_ID; // .env 파일에서 가져옴
        const REDIRECT_URI = encodeURIComponent("http://localhost:8080/auth/naver/callback"); // 네이버 개발자 센터에 등록한 콜백 URL
        const STATE = Math.random().toString(36).substring(2, 15); // 보안을 위한 임의의 문자열 (CSRF 방지)

        // 이 STATE 값은 나중에 콜백을 받을 때 일치하는지 확인해야 합니다.
        // 세션 스토리지나 로컬 스토리지에 저장해두는 것이 좋습니다.
        sessionStorage.setItem('naver_oauth_state', STATE); 

        const NAVER_AUTH_URL = `https://nid.naver.com/oauth2.0/authorize?response_type=code&client_id=${CLIENT_ID}&redirect_uri=${REDIRECT_URI}&state=${STATE}`;

        // 2. 생성된 URL로 사용자 리다이렉트
        window.location.href = NAVER_AUTH_URL; 
    };



    return (
        <div className="page">
            {/* 메인 컨텐츠 */}
            <main className="login-container">
                <h1 className="login-title">로그인 해주세요</h1>
                <hr className="login-hr" />

                <div className="easy-login">
                    <img
                        src="/login/naver_btn.png"
                        alt="Naver Login"
                        className="login-btn"
                        onClick={Naver_login}
                    />
                    <img
                        src="/login/kakao_login.png"
                        alt="Kakao Login"
                        className="login-btn"
                        onClick={kakao_login}
                    />
                </div>
            </main>

            {/* footer */}
            <footer>
                <div className="cooperator">화채</div>
                <div className="footer-info">
                    <div className="footerlist1">
                        <p className="Address">주소 : 경기 파주시 탄현면 헤이리로</p>
                        <p className="Representativ_name">대표자명 : 웨이렁</p>
                        <p className="PhoneNumber">Tel: 010-1234-5678</p>
                    </div>
                    <div className="footerlist2">
                        <p className="Fax">Fax : 123-1234-1234</p>
                        <p className="Mail">E-mail: Hwachae@naver.com</p>
                    </div>
                </div>
            </footer>
        </div>
    );
};

export default Login;
