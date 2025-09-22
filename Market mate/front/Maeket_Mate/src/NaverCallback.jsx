import React, { useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import axios from 'axios';

export default function NaverCallback() {
  const navigate = useNavigate();

  useEffect(() => {
    const params = new URLSearchParams(window.location.search);
    const code = params.get("code");
    const state = params.get("state");

    if (code && state) {
      axios.get("http://localhost:8080/api/auth/naver/callback", {
        params: { code, state }
      })
      .then(res => {
        console.log("✅ 네이버 로그인 사용자 정보:", res.data); 
        // 예: localStorage에 토큰 저장
        localStorage.setItem("user", JSON.stringify(res.data));

        // 로그인 후 홈 페이지로 이동
        navigate("/home");
      })
      .catch(err => {
        console.error("❌ 네이버 로그인 실패:", err);
      });
    }
  }, [navigate]);

  return <div>네이버 로그인 처리 중입니다...</div>;
}
