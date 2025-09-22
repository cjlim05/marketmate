import React, { useState, useEffect } from 'react';
import './MainEdit.css';

const MainEdit = () => {
  const [categories, setCategories] = useState([]);
  const [selectedCategory, setSelectedCategory] = useState('');
  const [deleteMode, setDeleteMode] = useState(false);
  const [menus, setMenus] = useState([]);
  const [updateMode, setUpdateMode] = useState(false);
  const [editedMenus, setEditedMenus] = useState({});

  // 메뉴 데이터 fetch
  useEffect(() => {
    fetch("http://localhost:8080/api/user/menus", { credentials: "include" })
      .then(async res => {
        if (!res.ok) throw new Error("메뉴 불러오기 실패");
        return res.json();
      })
      .then(data => {
        setMenus(data);
        const uniqueCategories = [...new Set(data.map(menu => menu.category))];
        setCategories(uniqueCategories);
      })
      .catch(err => alert(err.message));
  }, []);

  const handleCategoryClick = (category) => setSelectedCategory(category);
  const handleDeleteModeToggle = () => setDeleteMode(prev => !prev);
  const handleDeleteCategory = (categoryToDelete) => {
    setCategories(categories.filter(cat => cat !== categoryToDelete));
    if (selectedCategory === categoryToDelete) setSelectedCategory('');
  };

  // 메뉴 input 변경 처리
  const handleMenuChange = (menuId, field, value) => {
    setEditedMenus(prev => ({
      ...prev,
      [menuId]: { ...prev[menuId], [field]: value }
    }));
  };

  // 파일 input 처리 (파일명만 저장)
  const handleFileChange = (menuId, file) => {
    setEditedMenus(prev => ({
      ...prev,
      [menuId]: { ...prev[menuId], menuFile: file, menuImage: file.name }
    }));
  };

  // 메뉴 수정 서버 전송
  const handleUpdateMenus = () => {
    console.log("보내기전")
    if (updateMode) {
      const updates = Object.entries(editedMenus).map(([menuId, data]) => ({
        menuId,
        menuName: data.menuName,
        price: data.price,
        menuDescription: data.menuDescription,
        menuImage: data.menuImage // 파일명만 전달
      }));

      fetch('http://localhost:8080/api/user/{menuId}', {
        method: 'PUT',
        headers: {
          'Content-Type': 'application/json'
        },
        credentials: 'include',
        body: JSON.stringify(updates)
      })
      .then(console.log("보냄 "))
      .then(res => {
        if (!res.ok) throw new Error('메뉴 수정 실패');
        return res.json();
      })
      .then(() => {
        // 로컬 상태 반영
        const updatedMenus = menus.map(menu =>
          editedMenus[menu.menuId] ? { ...menu, ...editedMenus[menu.menuId] } : menu
        );
        setMenus(updatedMenus);
        setEditedMenus({});
        alert('메뉴가 성공적으로 수정되었습니다.');
      })
      .catch(err => alert(err.message));
    }
    setUpdateMode(prev => !prev);
  };

  return (
    <div>
      <header>메뉴 관리</header>

      {/* 카테고리 + 삭제 버튼 */}
      <div className="categoris-scroll-wrapper">
        <div className="categoris">
          {categories.map((cat, index) => (
            <div
              key={index}
              className={`category-item ${selectedCategory === cat ? 'active' : ''}`}
              onClick={() => handleCategoryClick(cat)}
            >
              {cat}
              {deleteMode && (
                <span
                  className="delete-x"
                  onClick={(e) => { e.stopPropagation(); handleDeleteCategory(cat); }}
                >
                  ×
                </span>
              )}
            </div>
          ))}
          <button className="delete-btn" onClick={handleDeleteModeToggle}>
            {deleteMode ? '삭제 취소' : '삭제하기'}
          </button>
        </div>
      </div>

      {/* 수정 버튼 */}
      <div>
        <button className='update-btn' onClick={handleUpdateMenus}>
          {updateMode ? '수정완료' : '수정하기'}
        </button>
      </div>

      {/* 메뉴 */}
      <div className="menus">
        {selectedCategory ? (
          <div className="menu-category">
            <h2>{selectedCategory}</h2>
            <div className="menu-list">
              {menus
                .filter(menu => menu.category === selectedCategory)
                .map(menu => (
                  <div key={menu.menuId} className="menu-card">
                    {updateMode ? (
                      <>
                        <input
                          type="text"
                          value={editedMenus[menu.menuId]?.menuName ?? menu.menuName}
                          onChange={(e) => handleMenuChange(menu.menuId, 'menuName', e.target.value)}
                        />
                        <input
                          type="number"
                          value={editedMenus[menu.menuId]?.price ?? menu.price}
                          onChange={(e) => handleMenuChange(menu.menuId, 'price', parseInt(e.target.value))}
                        />
                        <input
                          type="text"
                          value={editedMenus[menu.menuId]?.menuDescription ?? menu.menuDescription}
                          onChange={(e) => handleMenuChange(menu.menuId, 'menuDescription', e.target.value)}
                        />
                        <input
                          type="file"
                          onChange={(e) => handleFileChange(menu.menuId, e.target.files[0])}
                        />
                        {editedMenus[menu.menuId]?.menuImage && (
                          <p>첨부: {editedMenus[menu.menuId].menuImage}</p>
                        )}
                      </>
                    ) : (
                      <>
                        <img src={`/menus/${menu.menuImage}`} alt={menu.menuName} width={150} />
                        <h3>{menu.menuName}</h3>
                        <p>{menu.menuDescription}</p>
                        <p>가격: {menu.price}원</p>
                      </>
                    )}
                  </div>
                ))
              }
            </div>
          </div>
        ) : (
          <p>카테고리를 선택하세요.</p>
        )}
      </div>
    </div>
  );
};

export default MainEdit;
