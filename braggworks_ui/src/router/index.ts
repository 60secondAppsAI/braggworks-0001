import { createRouter, createWebHashHistory } from 'vue-router';
import { useAuth } from '../stores/auth';
import SignIn from '../components/SignIn.vue';
import Settings from '../components/Settings.vue';
import MyDashboard from '../components/MyDashboard.vue';

// Dynamic imports for module components
import DataCenters from '../components/DataCenters.vue';
import DataCenterDetail from '../components/DataCenterDetail.vue';
import Floorplans from '../components/Floorplans.vue';
import FloorplanDetail from '../components/FloorplanDetail.vue';
import Equipments from '../components/Equipments.vue';
import EquipmentDetail from '../components/EquipmentDetail.vue';
import SensorReadings from '../components/SensorReadings.vue';
import SensorReadingDetail from '../components/SensorReadingDetail.vue';
import Alerts from '../components/Alerts.vue';
import AlertDetail from '../components/AlertDetail.vue';
import MaintenanceWorkOrders from '../components/MaintenanceWorkOrders.vue';
import MaintenanceWorkOrderDetail from '../components/MaintenanceWorkOrderDetail.vue';
import Operators from '../components/Operators.vue';
import OperatorDetail from '../components/OperatorDetail.vue';
import TimeSeriesPoints from '../components/TimeSeriesPoints.vue';
import TimeSeriesPointDetail from '../components/TimeSeriesPointDetail.vue';
import ActivityEvents from '../components/ActivityEvents.vue';
import ActivityEventDetail from '../components/ActivityEventDetail.vue';

const routes = [
  {
    path: '/',
    name: 'home',
    redirect: '/dashboard'
  },
  {
    path: '/dashboard',
    name: 'Dashboard',
    component: MyDashboard
  },
  
  // Dynamic module routes
  {
    path: '/dataCenters',
    name: 'DataCenters',
    component: DataCenters
  },
  {
    path: '/dataCenter/:id',
    name: 'DataCenterDetail',
    component: DataCenterDetail,
    props: true
  },
  {
    path: '/floorplans',
    name: 'Floorplans',
    component: Floorplans
  },
  {
    path: '/floorplan/:id',
    name: 'FloorplanDetail',
    component: FloorplanDetail,
    props: true
  },
  {
    path: '/equipments',
    name: 'Equipments',
    component: Equipments
  },
  {
    path: '/equipment/:id',
    name: 'EquipmentDetail',
    component: EquipmentDetail,
    props: true
  },
  {
    path: '/sensorReadings',
    name: 'SensorReadings',
    component: SensorReadings
  },
  {
    path: '/sensorReading/:id',
    name: 'SensorReadingDetail',
    component: SensorReadingDetail,
    props: true
  },
  {
    path: '/alerts',
    name: 'Alerts',
    component: Alerts
  },
  {
    path: '/alert/:id',
    name: 'AlertDetail',
    component: AlertDetail,
    props: true
  },
  {
    path: '/maintenanceWorkOrders',
    name: 'MaintenanceWorkOrders',
    component: MaintenanceWorkOrders
  },
  {
    path: '/maintenanceWorkOrder/:id',
    name: 'MaintenanceWorkOrderDetail',
    component: MaintenanceWorkOrderDetail,
    props: true
  },
  {
    path: '/operators',
    name: 'Operators',
    component: Operators
  },
  {
    path: '/operator/:id',
    name: 'OperatorDetail',
    component: OperatorDetail,
    props: true
  },
  {
    path: '/timeSeriesPoints',
    name: 'TimeSeriesPoints',
    component: TimeSeriesPoints
  },
  {
    path: '/timeSeriesPoint/:id',
    name: 'TimeSeriesPointDetail',
    component: TimeSeriesPointDetail,
    props: true
  },
  {
    path: '/activityEvents',
    name: 'ActivityEvents',
    component: ActivityEvents
  },
  {
    path: '/activityEvent/:id',
    name: 'ActivityEventDetail',
    component: ActivityEventDetail,
    props: true
  },

  // Core application routes
  {
    path: '/signin',
    name: 'SignIn',
    component: SignIn
  },
//  {
//    path: '/users',
//    name: 'Users',
//    component: Users,
//    meta: { requiresAuth: true }
//  },
  {
    path: '/settings',
    name: 'Settings',
    component: Settings,
    meta: { requiresAuth: true }
  },
  {
    path: '/:pathMatch(.*)*',
    redirect: '/dashboard'
  }
];

const router = createRouter({
  history: createWebHashHistory(import.meta.env.BASE_URL),
  routes,
  scrollBehavior(to, from, savedPosition) {
    return savedPosition || { top: 0 };
  }
});

// Navigation guard for authentication
router.beforeEach((to, from, next) => {
  const auth = useAuth();
  
  if (to.meta.requiresAuth && !auth.isAuthenticated) {
    next({ name: 'SignIn', query: { redirect: to.fullPath } });
  } else if (to.name === 'SignIn' && auth.isAuthenticated) {
    next({ name: 'Dashboard' });
  } else {
    next();
  }
});

export default router;
