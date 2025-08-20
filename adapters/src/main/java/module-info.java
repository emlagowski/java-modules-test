module java.modules.test.adapters.main {
    requires spring.web;
    requires java.modules.test.adapters.external.api.main;
    requires java.modules.test.domain.main;

    uses io.github.emlagowski.testapp.adapters.externalapi.TestApi;
}