import React, { useState, useEffect } from 'react';
import './MainEdit.css';

const MainEdit = () => {
  const [categories, setCategories] = useState([]);
  const [selectedCategory, setSelectedCategory] = useState('');
  const [deleteMode, setDeleteMode] = useState(false);
  const [menus, setMenus] = useState([]);
  const [updateMode, setUpdateMode] = useState(false);
  const [editedMenus, setEditedMenus] = useState({});

  // 메뉴 데이터 fetch 함수
  const fetchMenus = () => {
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
  };

  useEffect(() => {
    fetchMenus();
  }, []);

  // 카테고리 선택
  const handleCategoryClick = (category) => setSelectedCategory(category);

  // 삭제 모드 토글
  const handleDeleteModeToggle = () => setDeleteMode(prev => !prev);

  // 카테고리 삭제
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
    if (updateMode) {
      const updates = menus.map(menu => ({
        menuId: menu.menuId,
        menuName: editedMenus[menu.menuId]?.menuName ?? menu.menuName,
        price: editedMenus[menu.menuId]?.price ?? menu.price,
        menuDescription: editedMenus[menu.menuId]?.menuDescription ?? menu.menuDescription,
        menuImage: editedMenus[menu.menuId]?.menuImage ?? menu.menuImage
      }));

      fetch('http://localhost:8080/api/user/updatemenus', {
        method: 'PUT',
        headers: { 'Content-Type': 'application/json' },
        credentials: 'include',
        body: JSON.stringify(updates)
      })
        .then(res => {
          if (!res.ok) throw new Error('메뉴 수정 실패');
          return res.json();
        })
        .then(() => {
          setEditedMenus({});
          alert('메뉴가 성공적으로 수정되었습니다.');
          fetchMenus(); // 수정 후 메뉴 다시 불러오기
        })
        .catch(err => alert(err.message));
    }
    setUpdateMode(prev => !prev);
  };

  // 메뉴 삭제 (Front에서만 삭제)
  const handleMenuDelete = (menuId) => {
    setMenus(prev => prev.filter(menu => menu.menuId !== menuId));
    // 삭제된 메뉴가 editedMenus에 있으면 제거
    setEditedMenus(prev => {
      const copy = { ...prev };
      delete copy[menuId];
      return copy;
    });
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
                        {/* 메뉴 삭제 버튼 */}
                        <button
                          className="menu-delete-btn"
                          onClick={() => handleMenuDelete(menu.menuId)}
                        >
                          ×
                        </button>

                        <input
                          type="text"
                          value={editedMenus[menu.menuId]?.menuName ?? menu.menuName}
                          onChange={(e) => handleMenuChange(menu.menuId, 'menuName', e.target.value)}
                        />
                        <input
                          type="number"
                          value={editedMenus[menu.menuId]?.price ?? menu.price}
                          onChange={(e) => {
                            const val = e.target.value;
                            handleMenuChange(menu.menuId, 'price', val ? parseInt(val) : 0);
                          }}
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
