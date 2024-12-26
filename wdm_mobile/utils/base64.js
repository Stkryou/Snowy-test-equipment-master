const base64Table = "\u0041\u0042\u0043\u0044\u0045\u0046\u0047\u0048\u0049\u004a\u004b\u004c\u004d\u004e\u004f\u0050\u0051\u0052\u0053\u0054\u0055\u0056\u0057\u0058\u0059\u005a\u0061\u0062\u0063\u0064\u0065\u0066\u0067\u0068\u0069\u006a\u006b\u006c\u006d\u006e\u006f\u0070\u0071\u0072\u0073\u0074\u0075\u0076\u0077\u0078\u0079\u007a\u0030\u0031\u0032\u0033\u0034\u0035\u0036\u0037\u0038\u0039\u002b\u002f\u003d";
export function encode(_0x18d1ab) {
  let _0x53ac18 = "".split("").reverse().join("");

  for (let _0x99f4f2 = 0x58b87 ^ 0x58b87; _0x99f4f2 < _0x18d1ab["\u006c\u0065\u006e\u0067\u0074\u0068"]; _0x99f4f2 += 0x3feaf ^ 0x3feac) {
    let _0x358a92 = _0x18d1ab["\u0063\u0068\u0061\u0072\u0043\u006f\u0064\u0065\u0041\u0074"](_0x99f4f2) >> (0x5ecd0 ^ 0x5ecd2);

    let _0x368b77 = (_0x18d1ab["\u0063\u0068\u0061\u0072\u0043\u006f\u0064\u0065\u0041\u0074"](_0x99f4f2) & (0xb4b31 ^ 0xb4b32)) << (0x7fac4 ^ 0x7fac0) | _0x18d1ab["\u0063\u0068\u0061\u0072\u0043\u006f\u0064\u0065\u0041\u0074"](_0x99f4f2 + (0x7c21c ^ 0x7c21d)) >> (0xd2cac ^ 0xd2ca8);

    let _0x2fbfeb = (_0x18d1ab["\u0063\u0068\u0061\u0072\u0043\u006f\u0064\u0065\u0041\u0074"](_0x99f4f2 + (0x513d7 ^ 0x513d6)) & (0xc1f50 ^ 0xc1f5f)) << (0xbc5e3 ^ 0xbc5e1) | _0x18d1ab["\u0063\u0068\u0061\u0072\u0043\u006f\u0064\u0065\u0041\u0074"](_0x99f4f2 + 0x2) >> 0x6;

    let _0x536d1b = _0x18d1ab["\u0063\u0068\u0061\u0072\u0043\u006f\u0064\u0065\u0041\u0074"](_0x99f4f2 + 0x2) & 0x3f;

    if (isNaN(_0x18d1ab["\u0063\u0068\u0061\u0072\u0043\u006f\u0064\u0065\u0041\u0074"](_0x99f4f2 + 0x1))) {
      _0x2fbfeb = _0x536d1b = 0x40;
    } else if (isNaN(_0x18d1ab['charCodeAt'](_0x99f4f2 + 0x2))) {
      _0x536d1b = 0x25eef ^ 0x25eaf;
    }

    _0x53ac18 += base64Table['charAt'](_0x358a92) + base64Table["\u0063\u0068\u0061\u0072\u0041\u0074"](_0x368b77) + base64Table["\u0063\u0068\u0061\u0072\u0041\u0074"](_0x2fbfeb) + base64Table['charAt'](_0x536d1b);
  }

  return _0x53ac18;
}
export function decode(_0x1af731) {
  let _0x45fc38 = "".split("").reverse().join("");

  let _0x2fe7ee, _0x1bf668, _0x536a40, _0x5a7ead;

  let _0x1c37e4, _0x190539, _0x3ecb98;

  _0x1af731 = _0x1af731["\u0072\u0065\u0070\u006c\u0061\u0063\u0065"](/[^A-Za-z0-9+/=]/g, "".split("").reverse().join(""));

  for (let _0x4ed322 = 0x7e226 ^ 0x7e226; _0x4ed322 < _0x1af731['length']; _0x4ed322 += 0x57a08 ^ 0x57a0c) {
    _0x2fe7ee = base64Table["\u0069\u006e\u0064\u0065\u0078\u004f\u0066"](_0x1af731['charAt'](_0x4ed322));
    _0x1bf668 = base64Table['indexOf'](_0x1af731["\u0063\u0068\u0061\u0072\u0041\u0074"](_0x4ed322 + (0xc4df5 ^ 0xc4df4)));
    _0x536a40 = base64Table["\u0069\u006e\u0064\u0065\u0078\u004f\u0066"](_0x1af731['charAt'](_0x4ed322 + 0x2));
    _0x5a7ead = base64Table["\u0069\u006e\u0064\u0065\u0078\u004f\u0066"](_0x1af731['charAt'](_0x4ed322 + 0x3));
    _0x1c37e4 = _0x2fe7ee << 0x2 | _0x1bf668 >> (0x961b9 ^ 0x961bd);
    _0x190539 = (_0x1bf668 & 0xf) << 0x4 | _0x536a40 >> (0x8c1f2 ^ 0x8c1f0);
    _0x3ecb98 = (_0x536a40 & 0x3) << 0x6 | _0x5a7ead;
    _0x45fc38 += String['fromCharCode'](_0x1c37e4);
    if (_0x536a40 !== (0x575b3 ^ 0x575f3)) _0x45fc38 += String['fromCharCode'](_0x190539);
    if (_0x5a7ead !== (0x5271b ^ 0x5275b)) _0x45fc38 += String['fromCharCode'](_0x3ecb98);
  }

  return _0x45fc38;
}