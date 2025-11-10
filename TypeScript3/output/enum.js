var roles;
(function (roles) {
    roles[roles["admin"] = 0] = "admin";
    roles[roles["teacher"] = 1] = "teacher";
    roles[roles["student"] = 2] = "student";
})(roles || (roles = {}));
var position = roles.admin;
console.log(position);
var post;
(function (post) {
    post["teacher"] = "syed";
    post["student"] = "abdul";
    post["staff"] = "rehman";
})(post || (post = {}));
var designation = post.staff;
console.log(designation);
