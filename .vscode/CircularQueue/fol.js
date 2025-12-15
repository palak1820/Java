let div= document.createElement("div")
div.classList.add("card")

let _name = document.createElement("h1");
_name.innerText="Raju"

let course = document.createElement("h1");
course.innerText="B.tech"

let branch = document.createElement("h1");
branch.innerText="cse"

div.appendChild(_name);
div.appendChild(course);
div.appendChild(branch);
