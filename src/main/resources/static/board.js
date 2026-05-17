const files = [];

function addFile() {
    // input[type=file]에서 선택된 파일 목록 가져옴
    const fileInput = document.getElementById('fileInput');

    // 여러 파일이 선택될 수 있으므로 반복 처리
    for (const file of fileInput.files) {
        // 배열에 파일 객체 추가 (submit 시 서버로 전송)
        files.push(file);

        // 화면에 파일명 표시
        const li = document.createElement('li');
        li.textContent = file.name;
        document.getElementById('fileList').appendChild(li);
    }

    // 파일 input 초기화
    fileInput.value = '';
}

async function submit() {
    // FormData: multipart/form-data 형식으로 데이터를 담는 객체
    // 텍스트 필드 + 파일을 함께 전송할 수 있음
    const formData = new FormData();
    formData.append('title',   document.getElementById('title').value);
    formData.append('content', document.getElementById('content').value);
    formData.append('email',   document.getElementById('email').value);

    // 파일 배열을 FormData에 추가
    files.forEach(file => {
        formData.append('files', file);
    });

    // fetch: 비동기 HTTP 요청
    const response = await fetch('/api/board', {
        method: 'POST',
        body: formData
    });

    const data = await response.text();
    document.getElementById('result').textContent = response.ok
        ? data
        : '등록 실패.';
}