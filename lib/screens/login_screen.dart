import 'package:flutter/material.dart';
import 'package:url_launcher/url_launcher.dart';

class LoginScreen extends StatefulWidget {
  final VoidCallback? onGuestClick;

  const LoginScreen({super.key, this.onGuestClick});

  @override
  State<LoginScreen> createState() => _LoginScreenState();
}

class _LoginScreenState extends State<LoginScreen> {
  bool isLoginTab = true;

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: const Color(0xFF0F0F10),
      body: SafeArea(
        child: SingleChildScrollView(
          padding: const EdgeInsets.symmetric(horizontal: 24, vertical: 40),
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.center,
            children: [
              const SizedBox(height: 60),
              const Icon(
                Icons.menu_book_rounded,
                size: 48,
                color: Color(0xFF6C63FF),
              ),
              const Text(
                "Lectia",
                style: TextStyle(
                  color: Colors.white,
                  fontSize: 24,
                  fontWeight: FontWeight.w900,
                  letterSpacing: 2,
                ),
              ),
              const SizedBox(height: 24),
              Container(
                width: double.infinity,
                height: 48,
                padding: const EdgeInsets.all(4),
                decoration: BoxDecoration(
                  color: Colors.white.withOpacity(0.05),
                  borderRadius: BorderRadius.circular(24),
                ),
                child: Row(
                  children: [
                    Expanded(
                      child: _TabButton(
                        text: "Giriş Yap",
                        isSelected: isLoginTab,
                        onTap: () => setState(() => isLoginTab = true),
                      ),
                    ),
                    Expanded(
                      child: _TabButton(
                        text: "Kayıt Ol",
                        isSelected: !isLoginTab,
                        onTap: () => setState(() => isLoginTab = false),
                      ),
                    ),
                  ],
                ),
              ),
              const SizedBox(height: 32),
              AnimatedSwitcher(
                duration: const Duration(milliseconds: 400),
                child: isLoginTab 
                    ? LoginForm(
                        key: const ValueKey('login'),
                        onSuccess: widget.onGuestClick,
                      ) 
                    : SignUpForm(
                        key: const ValueKey('signup'),
                        onSuccess: widget.onGuestClick,
                      ),
              ),
              const SizedBox(height: 40),
              _SocialSection(
                isLoginTab: isLoginTab,
                onGuestClick: widget.onGuestClick ?? () {},
                onToggleTab: () => setState(() => isLoginTab = !isLoginTab),
              ),
            ],
          ),
        ),
      ),
    );
  }
}

class _TabButton extends StatelessWidget {
  final String text;
  final bool isSelected;
  final VoidCallback onTap;

  const _TabButton({
    required this.text,
    required this.isSelected,
    required this.onTap,
  });

  @override
  Widget build(BuildContext context) {
    return GestureDetector(
      onTap: onTap,
      child: Container(
        alignment: Alignment.center,
        decoration: BoxDecoration(
          color: isSelected ? const Color(0xFF6C63FF) : Colors.transparent,
          borderRadius: BorderRadius.circular(20),
        ),
        child: Text(
          text,
          style: TextStyle(
            color: isSelected ? Colors.white : Colors.grey,
            fontWeight: FontWeight.bold,
            fontSize: 15,
          ),
        ),
      ),
    );
  }
}

class LoginForm extends StatefulWidget {
  final VoidCallback? onSuccess;
  const LoginForm({super.key, this.onSuccess});

  @override
  State<LoginForm> createState() => _LoginFormState();
}

class _LoginFormState extends State<LoginForm> {
  final _emailController = TextEditingController();
  final _passwordController = TextEditingController();
  bool rememberMe = false;

  @override
  Widget build(BuildContext context) {
    return Column(
      crossAxisAlignment: CrossAxisAlignment.start,
      children: [
        const Center(
          child: Text(
            "Hoş Geldiniz..",
            style: TextStyle(color: Colors.white, fontSize: 16, fontWeight: FontWeight.w300),
          ),
        ),
        const SizedBox(height: 8),
        const Text(
          "Giriş Yap",
          style: TextStyle(color: Colors.white, fontSize: 18, fontWeight: FontWeight.bold),
        ),
        const SizedBox(height: 24),
        _CustomTextField(
          icon: Icons.email,
          label: "E-posta",
          controller: _emailController,
        ),
        const SizedBox(height: 16),
        _CustomTextField(
          icon: Icons.lock,
          label: "Şifre",
          isPassword: true,
          controller: _passwordController,
        ),
        const SizedBox(height: 12),
        Row(
          mainAxisAlignment: MainAxisAlignment.spaceBetween,
          children: [
            GestureDetector(
              onTap: () => setState(() => rememberMe = !rememberMe),
              child: Row(
                children: [
                  Container(
                    width: 16,
                    height: 16,
                    decoration: BoxDecoration(
                      shape: BoxShape.circle,
                      border: Border.all(color: rememberMe ? const Color(0xFF6C63FF) : Colors.grey),
                      color: rememberMe ? const Color(0xFF6C63FF) : Colors.transparent,
                    ),
                    child: rememberMe ? const Icon(Icons.check, size: 10, color: Colors.white) : null,
                  ),
                  const Text("  Beni Hatırla", style: TextStyle(color: Colors.grey, fontSize: 12)),
                ],
              ),
            ),
            const Text("Şifremi Unuttum", style: TextStyle(color: Colors.grey, fontSize: 12)),
          ],
        ),
        const SizedBox(height: 32),
        SizedBox(
          width: double.infinity,
          height: 50,
          child: ElevatedButton(
            onPressed: () {
              if (_emailController.text.isEmpty || _passwordController.text.isEmpty) {
                ScaffoldMessenger.of(context).showSnackBar(
                  const SnackBar(content: Text("Lütfen e-posta ve şifre alanlarını doldurun.")),
                );
              } else {
                widget.onSuccess?.call();
              }
            },
            style: ElevatedButton.styleFrom(
              backgroundColor: Colors.white,
              foregroundColor: Colors.black,
              shape: RoundedRectangleBorder(borderRadius: BorderRadius.circular(25)),
            ),
            child: const Text("GİRİŞ YAP", style: TextStyle(fontWeight: FontWeight.bold)),
          ),
        ),
      ],
    );
  }
}

class SignUpForm extends StatefulWidget {
  final VoidCallback? onSuccess;
  const SignUpForm({super.key, this.onSuccess});

  @override
  State<SignUpForm> createState() => _SignUpFormState();
}

class _SignUpFormState extends State<SignUpForm> {
  final _userController = TextEditingController();
  final _emailController = TextEditingController();
  final _passwordController = TextEditingController();

  @override
  Widget build(BuildContext context) {
    return Column(
      crossAxisAlignment: CrossAxisAlignment.start,
      children: [
        const SizedBox(height: 24),
        const Text(
          "Hesap Oluştur",
          style: TextStyle(color: Colors.white, fontSize: 18, fontWeight: FontWeight.bold),
        ),
        const SizedBox(height: 24),
        _CustomTextField(icon: Icons.person, label: "Kullanıcı Adı", controller: _userController),
        const SizedBox(height: 16),
        _CustomTextField(icon: Icons.email, label: "E-posta", controller: _emailController),
        const SizedBox(height: 16),
        _CustomTextField(icon: Icons.lock, label: "Şifre", isPassword: true, controller: _passwordController),
        const SizedBox(height: 32),
        SizedBox(
          width: double.infinity,
          height: 50,
          child: ElevatedButton(
            onPressed: () {
              if (_userController.text.isEmpty || _emailController.text.isEmpty || _passwordController.text.isEmpty) {
                ScaffoldMessenger.of(context).showSnackBar(
                  const SnackBar(content: Text("Lütfen tüm alanları doldurun.")),
                );
              } else {
                widget.onSuccess?.call();
              }
            },
            style: ElevatedButton.styleFrom(
              backgroundColor: Colors.white,
              foregroundColor: Colors.black,
              shape: RoundedRectangleBorder(borderRadius: BorderRadius.circular(25)),
            ),
            child: const Text("KAYIT OL", style: TextStyle(fontWeight: FontWeight.bold)),
          ),
        ),
      ],
    );
  }
}

class _SocialSection extends StatelessWidget {
  final bool isLoginTab;
  final VoidCallback onGuestClick;
  final VoidCallback onToggleTab;

  const _SocialSection({
    required this.isLoginTab,
    required this.onGuestClick,
    required this.onToggleTab,
  });

  Future<void> _launchUrl(String url) async {
    final Uri uri = Uri.parse(url);
    if (!await launchUrl(uri)) {
      throw Exception('Could not launch $url');
    }
  }

  @override
  Widget build(BuildContext context) {
    return Column(
      children: [
        Row(
          children: [
            Expanded(child: Divider(color: Colors.white.withOpacity(0.1))),
            const Text("  VEYA  ", style: TextStyle(color: Colors.grey, fontSize: 10)),
            Expanded(child: Divider(color: Colors.white.withOpacity(0.1))),
          ],
        ),
        const SizedBox(height: 16),
        Row(
          mainAxisAlignment: MainAxisAlignment.center,
          children: [
            _SocialIcon(icon: Icons.facebook, color: const Color(0xFF1877F2), onTap: () => _launchUrl("https://www.facebook.com")),
            const SizedBox(width: 20),
            _SocialIcon(icon: Icons.g_mobiledata, color: const Color(0xFFEA4335), onTap: () => _launchUrl("https://www.google.com")),
            const SizedBox(width: 20),
            _SocialIcon(icon: Icons.close, color: Colors.white, onTap: () => _launchUrl("https://www.x.com")),
          ],
        ),
        const SizedBox(height: 24),
        GestureDetector(
          onTap: onGuestClick,
          child: const Text(
            "Misafir olarak devam et",
            style: TextStyle(color: Color(0xFF6C63FF), fontSize: 16, fontWeight: FontWeight.bold),
          ),
        ),
        const SizedBox(height: 8),
        GestureDetector(
          onTap: onToggleTab,
          child: Text(
            isLoginTab ? "Hesabın yok mu? Kayıt Ol" : "Zaten bir hesabın var mı? Giriş Yap",
            style: const TextStyle(color: Colors.grey, fontSize: 12),
          ),
        ),
      ],
    );
  }
}

class _SocialIcon extends StatelessWidget {
  final IconData icon;
  final Color color;
  final VoidCallback onTap;

  const _SocialIcon({required this.icon, required this.color, required this.onTap});

  @override
  Widget build(BuildContext context) {
    return InkWell(
      onTap: onTap,
      borderRadius: BorderRadius.circular(23),
      child: Container(
        width: 46,
        height: 46,
        decoration: BoxDecoration(
          shape: BoxShape.circle,
          color: Colors.white.withOpacity(0.05),
          border: Border.all(color: Colors.white.withOpacity(0.1)),
        ),
        child: Icon(icon, color: color, size: 24),
      ),
    );
  }
}

class _CustomTextField extends StatelessWidget {
  final IconData icon;
  final String label;
  final bool isPassword;
  final TextEditingController controller;

  const _CustomTextField({
    required this.icon,
    required this.label,
    required this.controller,
    this.isPassword = false,
  });

  @override
  Widget build(BuildContext context) {
    return TextField(
      controller: controller,
      obscureText: isPassword,
      style: const TextStyle(color: Colors.white),
      decoration: InputDecoration(
        hintText: label,
        hintStyle: const TextStyle(color: Colors.grey, fontSize: 14),
        prefixIcon: Icon(icon, color: Colors.grey, size: 18),
        filled: true,
        fillColor: Colors.white.withOpacity(0.03),
        enabledBorder: OutlineInputBorder(
          borderRadius: BorderRadius.circular(16),
          borderSide: BorderSide(color: Colors.white.withOpacity(0.1)),
        ),
        focusedBorder: OutlineInputBorder(
          borderRadius: BorderRadius.circular(16),
          borderSide: const BorderSide(color: Color(0xFF6C63FF)),
        ),
      ),
    );
  }
}
