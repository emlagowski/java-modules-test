module java.modules.test.infrastructure.main {
    requires java.modules.test.domain.main;
    requires spring.context;

    uses io.github.emlagowski.testapp.domain.Configuration;
}