HTTP Request
↓
CustomLoginFilter
└── create UsernamePasswordAuthenticationToken
└── call authenticate()
↓
AuthenticationManager
↓
AuthenticationProvider
└── validate password
└── return authenticated token
↑
CustomLoginFilter
└── store token in SecurityContext
