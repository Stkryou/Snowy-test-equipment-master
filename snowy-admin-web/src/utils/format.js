// 格式化日期
export const formatDate = (date)=> {
    const d = new Date(date);
    console.log(d)
    return `${d.getFullYear()}-${formatnum(d.getMonth()+1)}-${formatnum(d.getDate())} ${formatnum(d.getHours())}:${formatnum(d.getMinutes())}:${formatnum(d.getSeconds())}`
}
const formatnum = (num) => {
    return num<10? '0'+num : num
}