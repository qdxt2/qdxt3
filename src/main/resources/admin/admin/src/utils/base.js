const base = {
    get() {
        return {
            url : "http://localhost:8080/springboots9pp1fop/",
            name: "springboots9pp1fop",
            // 退出到首页链接
            indexUrl: 'http://localhost:8080/springboots9pp1fop/front/dist/index.html'
        };
    },
    getProjectName(){
        return {
            projectName: "购物商城系统"
        } 
    }
}
export default base
