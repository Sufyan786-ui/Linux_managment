const API = "http://localhost:8080";

function getPath() {
    return document.getElementById("path").value;
}

function showResult(message) {
    document.getElementById("result").innerText = message;
}

// Create Folder
async function createFolder() {

    const path = getPath();
    const foldername = document.getElementById("folderName").value;

    try {

        const response = await fetch(
            `${API}/folder?path=${encodeURIComponent(path)}&foldername=${encodeURIComponent(foldername)}`,
            {
                method: "POST"
            }
        );

        const data = await response.text();

        showResult(data);

    } catch (e) {

        showResult(e.message);

    }

}

// Create File
async function createFile() {

    const path = getPath();
    const filename = document.getElementById("fileName").value;

    try {

        const response = await fetch(
            `${API}/file?path=${encodeURIComponent(path)}&filename=${encodeURIComponent(filename)}`,
            {
                method: "POST"
            }
        );

        const data = await response.text();

        showResult(data);

    } catch (e) {

        showResult(e.message);

    }

}

// Delete
async function deleteFile() {

    const path = getPath();
    const name = document.getElementById("deleteName").value;

    try {

        const response = await fetch(
            `${API}/delete?path=${encodeURIComponent(path)}&name=${encodeURIComponent(name)}`,
            {
                method: "DELETE"
            }
        );

        const data = await response.text();

        showResult(data);

    } catch (e) {

        showResult(e.message);

    }

}

// Rename
async function renameFile() {

    const path = getPath();
    const oldname = document.getElementById("oldName").value;
    const newname = document.getElementById("newName").value;

    try {

        const response = await fetch(
            `${API}/rename?path=${encodeURIComponent(path)}&oldname=${encodeURIComponent(oldname)}&newname=${encodeURIComponent(newname)}`,
            {
                method: "PUT"
            }
        );

        const data = await response.text();

        showResult(data);

    } catch (e) {

        showResult(e.message);

    }

}

// Copy
async function copyFile() {

    const path = getPath();
    const source = document.getElementById("copySource").value;
    const destination = document.getElementById("copyDestination").value;

    try {

        const response = await fetch(
            `${API}/copy?path=${encodeURIComponent(path)}&source=${encodeURIComponent(source)}&destination=${encodeURIComponent(destination)}`,
            {
                method: "POST"
            }
        );

        const data = await response.text();

        showResult(data);

    } catch (e) {

        showResult(e.message);

    }

}

// Move
async function moveFile() {

    const path = getPath();
    const source = document.getElementById("moveSource").value;
    const destination = document.getElementById("moveDestination").value;

    try {

        const response = await fetch(
            `${API}/move?path=${encodeURIComponent(path)}&source=${encodeURIComponent(source)}&destination=${encodeURIComponent(destination)}`,
            {
                method: "PUT"
            }
        );

        const data = await response.text();

        showResult(data);

    } catch (e) {

        showResult(e.message);

    }

}

// Read File
async function readFile() {

    const path = getPath();
    const filename = document.getElementById("readFile").value;

    try {

        const response = await fetch(
            `${API}/read?path=${encodeURIComponent(path)}&filename=${encodeURIComponent(filename)}`
        );

        const data = await response.text();

        showResult(data);

    } catch (e) {

        showResult(e.message);

    }

}

// Write File
async function writeFile() {

    const path = getPath();
    const filename = document.getElementById("writeFile").value;
    const content = document.getElementById("content").value;

    try {

        const response = await fetch(
            `${API}/write?path=${encodeURIComponent(path)}&filename=${encodeURIComponent(filename)}&content=${encodeURIComponent(content)}`,
            {
                method: "POST"
            }
        );

        const data = await response.text();

        showResult(data);

    } catch (e) {

        showResult(e.message);

    }

}

// List Files
async function listFiles() {

    const path = getPath();

    try {

        const response = await fetch(
            `${API}/list?path=${encodeURIComponent(path)}`
        );

        const files = await response.json();

        let html = "";

        files.forEach(file => {

            html += `<li>${file}</li>`;

        });

        document.getElementById("fileList").innerHTML = html;

        showResult("Directory Loaded Successfully");

    } catch (e) {

        showResult(e.message);

    }

}