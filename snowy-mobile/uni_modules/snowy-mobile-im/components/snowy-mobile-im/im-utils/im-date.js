// 格式化时间为 2025-01-19 10:10:10
export const dateTimeFormat = (date) => {
  if (typeof date === 'string' || typeof date === 'number') {
    const d = new Date(date);
    const year = d.getFullYear();
    const month = String(d.getMonth() + 1).padStart(2, '0');
    const day = String(d.getDate()).padStart(2, '0');
    const hours = String(d.getHours()).padStart(2, '0');
    const minutes = String(d.getMinutes()).padStart(2, '0');
    const seconds = String(d.getSeconds()).padStart(2, '0');
    
    return `${year}-${month}-${day} ${hours}:${minutes}:${seconds}`;
  }
  return ''
}


export const getUploadType = () => {
  return 'Dynamic'
}