import { createRouter, createWebHistory } from "vue-router";

import LoginView from "../views/LoginView.vue";
import SignupView from "../views/SignupView.vue";
import ProductsView from "../views/ProductsView.vue";

const routes = [
    {
        path: "/",
        component: LoginView
    },
    {
        path: "/signup",
        component: SignupView
    },
    {
        path: "/products",
        component: ProductsView
    }
];

const router = createRouter({
    history: createWebHistory(),
    routes
});

export default router;