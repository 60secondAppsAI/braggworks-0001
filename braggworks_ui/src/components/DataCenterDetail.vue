<script setup lang="ts">
import http from "../http-common";
import { ref, onMounted, computed } from 'vue';
import { useRoute } from 'vue-router';
import AppHeader from './AppHeader.vue';

const route = useRoute();

const API_BASE_URL = http.defaults.baseURL;

const dataCenterId = computed(() => route.params.id as string);
const dataCenterData = ref<any>(null);
const isLoading = ref(true);
const error = ref('');
const activeTab = ref('Details');

const loadDataCenterDetails = async () => {
  isLoading.value = true;
  error.value = '';

  try {
    const response = await fetch(`${API_BASE_URL}/dataCenter/${dataCenterId.value}`);
    
    if (!response.ok) {
      throw new Error(`HTTP error! status: ${response.status}`);
    }
    
    dataCenterData.value = await response.json();
  } catch (err: any) {
    console.error('Failed to load dataCenter details:', err);
    error.value = err.message || 'Failed to load dataCenter details';
  } finally {
    isLoading.value = false;
  }
};


const getDataCenterIcon = (dataCenter: any) => {
  const icons = ['👤', '👨', '👩', '🧑', '👱', '🧔', '👨‍💼', '👩‍💼', '🧑‍💻', '👨‍🔬'];
  return icons[dataCenter.dataCenterId % icons.length];
};

onMounted(() => {
  loadDataCenterDetails();
});
</script>

<template>
  <div class="dataCenter-detail-page">
    <AppHeader />

    <main class="detail-content">
      <!-- Loading State -->
      <div v-if="isLoading" class="loading-state">
        <div class="loading-spinner"></div>
        <p class="loading-text">Loading dataCenter details...</p>
      </div>

      <!-- Error State -->
      <div v-else-if="error" class="error-state">
        <div class="error-icon">⚠️</div>
        <h3 class="error-title">Failed to Load DataCenter</h3>
        <p class="error-message">{{ error }}</p>
        <button @click="loadDataCenterDetails" class="retry-button">
          Try Again
        </button>
      </div>

      <!-- DataCenter Details -->
      <div v-else-if="dataCenterData" class="dataCenter-details">
        <div class="dataCenter-header-section">
          <div class="dataCenter-icon-large">{{ getDataCenterIcon(dataCenterData) }}</div>
          <div class="dataCenter-header-info">
            <h1 class="dataCenter-title">{{ dataCenterData.name || 'Unknown DataCenter' }}</h1>
            <p class="dataCenter-subtitle">DataCenter ID: {{ dataCenterData.dataCenterId }}</p>
          </div>
        </div>

        <!-- Tabs Section -->
        <div class="tabs-section">
          <div class="tabs-container">
            <div class="tabs-nav">
              <button 
                v-for="tab in ['Details', 'Contact', 'Activity']"
                :key="tab"
                @click="activeTab = tab"
                :class="['tab-button', { active: activeTab === tab }]"
              >
                {{ tab }}
              </button>
            </div>
            
            <div class="tab-content">
              <!-- Details Tab -->
              <div v-if="activeTab === 'Details'" class="tab-panel">
                <div class="details-section">
                  <h2 class="section-title">DataCenter Information</h2>
                  <div class="info-grid">
                    <div class="info-item">
                      <span class="info-label">DataCenter ID</span>
                      <span class="info-value">{{ dataCenterData.dataCenterId }}</span>
                    </div>

                    <div class="info-item">
                      <span class="info-label">DataCenterId</span>
                      <span class="info-value">{{ dataCenterData.dataCenterId || 'N/A' }}</span>
                    </div>
                    <div class="info-item">
                      <span class="info-label">Name</span>
                      <span class="info-value">{{ dataCenterData.name || 'N/A' }}</span>
                    </div>
                    <div class="info-item">
                      <span class="info-label">FacilityCode</span>
                      <span class="info-value">{{ dataCenterData.facilityCode || 'N/A' }}</span>
                    </div>
                    <div class="info-item">
                      <span class="info-label">GeoCoordinates</span>
                      <span class="info-value">{{ dataCenterData.geoCoordinates || 'N/A' }}</span>
                    </div>
                    <div class="info-item">
                      <span class="info-label">LocalTimeZone</span>
                      <span class="info-value">{{ dataCenterData.localTimeZone || 'N/A' }}</span>
                    </div>
                    <div class="info-item">
                      <span class="info-label">OperationalStatus</span>
                      <span class="info-value">{{ dataCenterData.operationalStatus || 'N/A' }}</span>
                    </div>
                    <div class="info-item">
                      <span class="info-label">FacilityTier</span>
                      <span class="info-value">{{ dataCenterData.facilityTier || 'N/A' }}</span>
                    </div>
                    <div class="info-item">
                      <span class="info-label">CapacityUtilization</span>
                      <span class="info-value">{{ dataCenterData.capacityUtilization || 'N/A' }}</span>
                    </div>
                    <div class="info-item">
                      <span class="info-label">RackCount</span>
                      <span class="info-value">{{ dataCenterData.rackCount || 'N/A' }}</span>
                    </div>
                    <div class="info-item">
                      <span class="info-label">ServerCount</span>
                      <span class="info-value">{{ dataCenterData.serverCount || 'N/A' }}</span>
                    </div>
                    <div class="info-item">
                      <span class="info-label">NetworkDeviceCount</span>
                      <span class="info-value">{{ dataCenterData.networkDeviceCount || 'N/A' }}</span>
                    </div>
                    <div class="info-item">
                      <span class="info-label">StorageDeviceCount</span>
                      <span class="info-value">{{ dataCenterData.storageDeviceCount || 'N/A' }}</span>
                    </div>
                    <div class="info-item">
                      <span class="info-label">PowerUsage</span>
                      <span class="info-value">{{ dataCenterData.powerUsage || 'N/A' }}</span>
                    </div>
                    <div class="info-item">
                      <span class="info-label">CurrentPUE</span>
                      <span class="info-value">{{ dataCenterData.currentPUE || 'N/A' }}</span>
                    </div>
                    <div class="info-item">
                      <span class="info-label">Temperature</span>
                      <span class="info-value">{{ dataCenterData.temperature || 'N/A' }}</span>
                    </div>
                    <div class="info-item">
                      <span class="info-label">Humidity</span>
                      <span class="info-value">{{ dataCenterData.humidity || 'N/A' }}</span>
                    </div>
                    <div class="info-item">
                      <span class="info-label">CoolingLoad</span>
                      <span class="info-value">{{ dataCenterData.coolingLoad || 'N/A' }}</span>
                    </div>
                    <div class="info-item">
                      <span class="info-label">NetworkThroughput</span>
                      <span class="info-value">{{ dataCenterData.networkThroughput || 'N/A' }}</span>
                    </div>
                    <div class="info-item">
                      <span class="info-label">ActiveAlertCount</span>
                      <span class="info-value">{{ dataCenterData.activeAlertCount || 'N/A' }}</span>
                    </div>
                    <div class="info-item">
                      <span class="info-label">UptimePercentage</span>
                      <span class="info-value">{{ dataCenterData.uptimePercentage || 'N/A' }}</span>
                    </div>
                    <div class="info-item">
                      <span class="info-label">FacilityManager</span>
                      <span class="info-value">{{ dataCenterData.facilityManager || 'N/A' }}</span>
                    </div>
                    <div class="info-item">
                      <span class="info-label">LastInspectionDate</span>
                      <span class="info-value">{{ dataCenterData.lastInspectionDate || 'N/A' }}</span>
                    </div>

                  </div>
                </div>
              </div>

              <!-- Activity Tab -->
              <div v-else-if="activeTab === 'Activity'" class="tab-panel">
                <div class="empty-tab-state">
                  <div class="empty-icon">📊</div>
                  <h3>Activity Log</h3>
                  <p>DataCenter activity and history will be available here.</p>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </main>
  </div>
</template>

<style scoped>
.dataCenter-detail-page {
  min-height: 100vh;
  background: var(--color-bg-dark);
  color: var(--color-text-primary);
}

.detail-header {
  background: var(--color-bg-medium);
  border-bottom: 1px solid var(--color-border-light);
  padding: 20px 0;
}

.header-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 24px;
}

.back-button {
  background: var(--color-bg-light);
  border: 1px solid var(--color-border-medium);
  color: var(--color-text-primary);
  padding: 10px 20px;
  border-radius: 8px;
  cursor: pointer;
  font-size: 0.95rem;
  transition: all 0.2s ease;
}

.back-button:hover {
  background: var(--color-bg-light);
  border-color: var(--color-primary);
}

.detail-content {
  max-width: 1200px;
  margin: 0 auto;
  padding: 40px 24px;
}

.loading-state,
.error-state {
  text-align: center;
  padding: 80px 24px;
}

.loading-spinner {
  width: 48px;
  height: 48px;
  border: 4px solid var(--color-border-medium);
  border-top: 4px solid var(--color-primary);
  border-radius: 50%;
  animation: spin 1s linear infinite;
  margin: 0 auto 24px;
}

.loading-text {
  color: var(--color-text-secondary);
  font-size: 1.1rem;
  margin: 0;
}

.error-icon {
  font-size: 4rem;
  margin-bottom: 24px;
}

.error-title {
  font-size: 1.5rem;
  font-weight: 600;
  margin: 0 0 12px 0;
  color: var(--color-text-primary);
}

.error-message {
  color: var(--color-text-secondary);
  margin: 0 0 32px 0;
  font-size: 1rem;
}

.retry-button {
  background: linear-gradient(135deg, var(--color-primary), var(--color-primary-dark));
  border: none;
  color: var(--color-text-primary);
  padding: 12px 24px;
  font-size: 1rem;
  font-weight: 600;
  border-radius: 8px;
  cursor: pointer;
  transition: all 0.2s ease;
}

.retry-button:hover {
  background: linear-gradient(135deg, var(--color-primary-dark), var(--color-primary));
  transform: translateY(-1px);
}

.dataCenter-header-section {
  display: flex;
  align-items: flex-start;
  gap: 32px;
  margin-bottom: 48px;
  padding: 32px;
  background: var(--color-bg-medium);
  border-radius: 16px;
  border: 1px solid var(--color-border-light);
}

.dataCenter-icon-large {
  font-size: 4rem;
  flex-shrink: 0;
}

.dataCenter-header-info {
  flex: 1;
}

.dataCenter-title {
  font-size: 2.5rem;
  font-weight: 700;
  margin: 0 0 8px 0;
  background: linear-gradient(135deg, var(--color-primary), var(--color-primary-dark));
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
}

.dataCenter-subtitle {
  font-size: 1.125rem;
  color: var(--color-text-secondary);
  margin: 0;
  line-height: 1.6;
}

/* Tabs Styles */
.tabs-section {
  max-width: 1200px;
  margin: 0 auto 40px;
  padding: 0 24px;
}

.tabs-container {
  background: var(--color-bg-medium);
  border-radius: 16px;
  border: 1px solid var(--color-border-light);
  overflow: hidden;
}

.tabs-nav {
  display: flex;
  background: var(--color-bg-light);
  border-bottom: 1px solid var(--color-border-light);
  overflow-x: auto;
}

.tab-button {
  background: transparent;
  border: none;
  color: var(--color-text-secondary);
  padding: 16px 24px;
  font-size: 0.95rem;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s ease;
  border-bottom: 3px solid transparent;
  white-space: nowrap;
  flex-shrink: 0;
}

.tab-button:hover {
  color: var(--color-text-primary);
  background: rgba(52, 152, 219, 0.1);
}

.tab-button.active {
  color: var(--color-primary);
  border-bottom-color: var(--color-primary);
  background: rgba(52, 152, 219, 0.1);
}

.tab-content {
  min-height: 400px;
}

.tab-panel {
  padding: 32px;
  animation: fadeIn 0.3s ease;
}

@keyframes fadeIn {
  from { opacity: 0; transform: translateY(10px); }
  to { opacity: 1; transform: translateY(0); }
}

.tab-content-section {
  background: var(--color-bg-light);
  border-radius: 12px;
  padding: 24px;
  border: 1px solid var(--color-border-light);
}

.empty-tab-state {
  text-align: center;
  padding: 60px 20px;
  color: var(--color-text-secondary);
}

.empty-tab-state .empty-icon {
  font-size: 3rem;
  margin-bottom: 16px;
}

.empty-tab-state h3 {
  font-size: 1.25rem;
  margin: 0 0 8px 0;
  color: var(--color-text-primary);
}

.empty-tab-state p {
  margin: 0;
  font-size: 0.95rem;
}

.details-section {
  background: var(--color-bg-medium);
  border-radius: 16px;
  padding: 32px;
  border: 1px solid var(--color-border-light);
}

.section-title {
  font-size: 1.5rem;
  font-weight: 600;
  margin: 0 0 24px 0;
  color: var(--color-text-primary);
}

.info-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 16px;
}

.info-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 12px 0;
  border-bottom: 1px solid var(--color-border-light);
}

.info-label {
  font-weight: 500;
  color: var(--color-text-secondary);
}

.info-value {
  font-weight: 600;
  color: var(--color-text-primary);
  text-align: right;
}

.contact-details {
  display: flex;
  flex-direction: column;
  gap: 24px;
}

.contact-item {
  display: flex;
  align-items: center;
  gap: 16px;
  padding: 20px;
  background: var(--color-bg-medium);
  border-radius: 12px;
  border: 1px solid var(--color-border-light);
}

.contact-icon {
  font-size: 2rem;
  flex-shrink: 0;
}

.contact-info h3 {
  font-size: 1.1rem;
  font-weight: 600;
  margin: 0 0 4px 0;
  color: var(--color-text-primary);
}

.contact-info p {
  margin: 0;
  color: var(--color-text-secondary);
  font-size: 0.95rem;
}

@keyframes spin {
  0% { transform: rotate(0deg); }
  100% { transform: rotate(360deg); }
}

@media (max-width: 768px) {
  .dataCenter-header-section {
    flex-direction: column;
    gap: 20px;
    text-align: center;
  }
  
  .dataCenter-title {
    font-size: 2rem;
  }
  
  .info-grid {
    grid-template-columns: 1fr;
  }
  
  .info-item {
    flex-direction: column;
    align-items: flex-start;
    gap: 4px;
  }
  
  .info-value {
    text-align: left;
  }
  
  .contact-item {
    flex-direction: column;
    text-align: center;
    gap: 12px;
  }
}
</style>
