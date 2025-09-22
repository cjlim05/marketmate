import { StrictMode } from 'react';
import { createRoot } from 'react-dom/client';
import { BrowserRouter, Routes, Route } from 'react-router-dom';
import Login from './Login.jsx';
import StoreRegister from './StoreRegister.jsx';
import MenuMain from './MenuMain.jsx';

createRoot(document.getElementById('root')).render(
  <StrictMode>
    <BrowserRouter>
      <Routes>
        {/* 기본 경로 설정 */}
        <Route path="/login" element={<Login />} />
        
        {/* /main 경로에 MainEdit 컴포넌트 연결 */}
        <Route path="/Menus" element={<MenuMain />} />
        
        {/* /store-register 경로에 StoreRegister 컴포넌트 연결 */}
        <Route path="/store-register" element={<StoreRegister />} />
      </Routes>
    </BrowserRouter>
  </StrictMode>
);