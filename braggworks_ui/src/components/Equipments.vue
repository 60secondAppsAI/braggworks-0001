<script setup lang="ts">
import http from "../http-common";
import { ref, onMounted, computed, nextTick } from 'vue';
import { useRouter } from 'vue-router';
import AppHeader from './AppHeader.vue';
//import { useAuth } from '../stores/auth';

//const { api } = useAuth();

const router = useRouter();

const API_BASE_URL = http.defaults.baseURL;

const equipments = ref<any[]>([]);
const isLoading = ref(true);
const error = ref('');
const searchQuery = ref('');
const currentPage = ref(0);
const totalPages = ref(0);
const totalElements = ref(0);
const pageSize = ref(20);
const searchInputRef = ref<HTMLInputElement | null>(null);
const viewMode = ref<'cards' | 'table'>('table');
const sortBy = ref('equipmentId');
const sortOrder = ref('desc');

const shouldMaintainFocus = ref(false);

const filteredEquipments = computed(() => {
  return equipments.value;
});

const visiblePages = computed(() => {
  const maxVisible = 5;
  const half = Math.floor(maxVisible / 2);
  
  let start = Math.max(0, currentPage.value - half);
  let end = Math.min(totalPages.value - 1, start + maxVisible - 1);
  
  // Adjust start if we're near the end
  if (end - start + 1 < maxVisible) {
    start = Math.max(0, end - maxVisible + 1);
  }
  
  const pages = [];
  for (let i = start; i <= end; i++) {
    pages.push(i);
  }
  
  return pages;
});

const loadEquipments = async (page = 0) => {
  const wasSearchFocused = document.activeElement === searchInputRef.value;
  
  isLoading.value = true;
  error.value = '';

  try {
    const response = await fetch(`${API_BASE_URL}/equipment/equipments?sortBy=${sortBy.value}&sortOrder=${sortOrder.value}&searchQuery=${searchQuery.value}&page=${page}&size=${pageSize.value}`);
    
    if (!response.ok) {
      throw new Error(`HTTP error! status: ${response.status}`);
    }
    
    const data = await response.json();
    
    equipments.value = data.equipments || [];
    totalElements.value = data.totalElements || 0;
    totalPages.value = Math.ceil(totalElements.value / pageSize.value);
    currentPage.value = page;
  } catch (err: any) {
    console.error('Get equipments error:', err);
    error.value = err.message || 'Failed to load equipments';
  }

  isLoading.value = false;
  
  // Restore focus if it was on search input before API call
  if (wasSearchFocused && searchInputRef.value) {
    nextTick(() => {
      searchInputRef.value?.focus();
    });
  }
};

const handleSearch = () => {
  shouldMaintainFocus.value = true;
  loadEquipments(0);
};

const handleSearchBlur = (event: FocusEvent) => {
  // Prevent blur if we should maintain focus or clicking within search container
  const relatedTarget = event.relatedTarget as HTMLElement;
  if (shouldMaintainFocus.value || (relatedTarget && searchInputRef.value?.contains(relatedTarget))) {
    event.preventDefault();
    searchInputRef.value?.focus();
    return;
  }
  shouldMaintainFocus.value = false;
};

const handleSearchKeydown = (event: KeyboardEvent) => {
  // Allow Escape key to blur the search input
  if (event.key === 'Escape') {
    shouldMaintainFocus.value = false;
    searchInputRef.value?.blur();
  }
};

const handleSort = (column: string) => {
  if (sortBy.value === column) {
    // Toggle sort order if same column
    sortOrder.value = sortOrder.value === 'asc' ? 'desc' : 'asc';
  } else {
    // Set new column and default to ascending
    sortBy.value = column;
    sortOrder.value = 'asc';
  }
  loadEquipments(0);
};

const getSortIcon = (column: string) => {
  if (sortBy.value !== column) return '↕️';
  return sortOrder.value === 'asc' ? '↑' : '↓';
};

const nextPage = () => {
  if (currentPage.value < totalPages.value - 1) {
    loadEquipments(currentPage.value + 1);
  }
};

const prevPage = () => {
  if (currentPage.value > 0) {
    loadEquipments(currentPage.value - 1);
  }
};

const goToPage = (page: number) => {
  if (page >= 0 && page < totalPages.value) {
    loadEquipments(page);
  }
};

const getEquipmentIcon = (equipment: any) => {
  const icons = ['👤', '👨', '👩', '🧑', '👱', '🧔', '👨‍💼', '👩‍💼', '🧑‍💻', '👨‍🔬'];
  return icons[equipment.equipmentId % icons.length];
};

const viewEquipmentDetails = (equipment: any) => {
  router.push({ name: 'EquipmentDetail', params: { id: equipment.equipmentId } });
};

const toggleView = () => {
  viewMode.value = viewMode.value === 'cards' ? 'table' : 'cards';
};

const isDarkMode = ref(true);

const lightPalette = {
  '--color-primary': '#2196f3',
  '--color-primary-dark': '#1976d2',
  '--color-bg-dark': '#f0f8ff',
  '--color-bg-medium': '#e3f2fd',
  '--color-bg-light': '#bbdefb',
  '--color-text-primary': '#0d47a1',
  '--color-text-secondary': 'rgba(13, 71, 161, 0.8)',
  '--color-text-muted': 'rgba(13, 71, 161, 0.7)',
  '--color-text-placeholder': 'rgba(13, 71, 161, 0.5)',
  '--color-border-light': 'rgba(13, 71, 161, 0.1)',
  '--color-border-medium': 'rgba(13, 71, 161, 0.2)',
  '--color-border-dark': 'rgba(13, 71, 161, 0.3)',
  '--color-success': '#4caf50',
  '--color-warning': '#ff9800',
  '--color-error': '#f44336',
  '--color-muted': '#607d8b'
};

const darkPalette = {
  '--color-primary': '#3498db',
  '--color-primary-dark': '#2980b9',
  '--color-bg-dark': '#282c34',
  '--color-bg-medium': '#353b48',
  '--color-bg-light': '#3e4451',
  '--color-text-primary': '#d3d7de',
  '--color-text-secondary': 'rgba(211, 215, 222, 0.8)',
  '--color-text-muted': 'rgba(211, 215, 222, 0.7)',
  '--color-text-placeholder': 'rgba(211, 215, 222, 0.5)',
  '--color-border-light': 'rgba(211, 215, 222, 0.1)',
  '--color-border-medium': 'rgba(211, 215, 222, 0.2)',
  '--color-border-dark': 'rgba(211, 215, 222, 0.3)',
  '--color-success': '#27ae60',
  '--color-warning': '#f39c12',
  '--color-error': '#e74c3c',
  '--color-muted': '#95a5a6'
};

const applyPalette = (palette: Record<string, string>) => {
  Object.entries(palette).forEach(([property, value]) => {
    document.documentElement.style.setProperty(property, value);
  });
};

const loadThemeState = () => {
  const savedDarkMode = localStorage.getItem('app-is-dark-mode');
  if (savedDarkMode !== null) {
    isDarkMode.value = savedDarkMode === 'true';
  }
};

const toggleDarkMode = () => {
  isDarkMode.value = !isDarkMode.value;
  localStorage.setItem('app-is-dark-mode', isDarkMode.value.toString());
  
  if (isDarkMode.value) {
    applyPalette(darkPalette);
  } else {
    applyPalette(lightPalette);
  }
};

onMounted(() => {
  loadThemeState();
  loadEquipments();
});
</script>

<template>
  <div class="equipments-page">
    <AppHeader />
    
    <header class="equipments-header">
      <div class="header-row">
        <div class="header-content">
          <div class="header-info">
            <div class="title-row">
              <h1 class="page-title">Equipments</h1>
              <div class="equipments-count-inline" v-if="!isLoading">
                ({{ totalElements }})
              </div>
            </div>
          </div>
        </div>

        <div class="search-box-header">
          <input
            ref="searchInputRef"
            v-model="searchQuery"
            @input="handleSearch"
            @blur="handleSearchBlur"
            @keydown="handleSearchKeydown"
            type="text"
            placeholder="Search equipments..."
            class="search-input"
          />
        </div>

        <div class="controls-container">
          <button @click="toggleDarkMode" class="dark-mode-toggle-button" :title="isDarkMode ? 'Light Mode' : 'Dark Mode'">
            {{ isDarkMode ? '🌙' : '☀️' }}
          </button>
          <button @click="toggleView" class="toggle-view-button" :title="viewMode === 'cards' ? 'Table View' : 'Card View'">
            {{ viewMode === 'cards' ? '📋' : '🔲' }}
          </button>
          <div v-if="totalPages > 1" class="pagination">
            <div class="pagination-info">
              <button 
                @click="prevPage" 
                :disabled="currentPage === 0"
                class="pagination-button"
              >
                <
              </button>
              
              <span class="page-numbers">
                <button
                  v-for="page in visiblePages"
                  :key="page"
                  @click="goToPage(page)"
                  :class="['page-number', { active: currentPage === page }]"
                >
                  {{ page + 1 }}
                </button>
              </span>
              <button 
                @click="nextPage" 
                :disabled="currentPage >= totalPages - 1"
                class="pagination-button"
              >
                >
              </button>
              <div class="page-size-selector">
                <select 
                  v-model="pageSize" 
                  @change="loadEquipments(0)"
                  class="page-size-select"
                >
                  <option value="10">10 / page</option>
                  <option value="20">20 / page</option>
                  <option value="50">50 / page</option>
                  <option value="100">100 / page</option>
                </select>
              </div>
            </div>
          </div>
        </div>
      </div>
    </header>

    <main class="equipments-content">
      <!-- Loading State -->
      <div v-if="isLoading" class="loading-state">
        <div class="loading-spinner-large"></div>
        <p class="loading-text">Loading equipments...</p>
      </div>

      <!-- Error State -->
      <div v-else-if="error" class="error-state">
        <div class="error-icon">⚠️</div>
        <h3 class="error-title">Failed to Load Equipments</h3>
        <p class="error-message">{{ error }}</p>
        <button @click="loadEquipments()" class="retry-button">
          Try Again
        </button>
      </div>

      <!-- Empty State -->
      <div v-else-if="filteredEquipments.length === 0" class="empty-state">
        <div class="empty-icon">👥</div>
        <h3 class="empty-title">No Equipments Found</h3>
        <p class="empty-message">
          {{ searchQuery ? 'No equipments match your search criteria.' : 'No equipments found in the system.' }}
        </p>
      </div>

      <!-- Equipments Grid -->
      <div v-else-if="viewMode === 'cards'" class="equipments-grid">
        <div
          v-for="equipment in filteredEquipments"
          :key="equipment.equipmentId"
          class="equipment-card"
          @click="viewEquipmentDetails(equipment)"
        >
          <div class="equipment-header">
            <div class="equipment-icon">
              {{ getEquipmentIcon(equipment) }}
            </div>
          </div>

          <div class="equipment-info">
            <h3 class="equipment-name">{{ equipment.name || 'Unknown Equipment' }}</h3>
            <p class="equipment-description">
              Equipment ID: {{ equipment.equipmentId }}
            </p>
            
            <div class="equipment-metadata">

              <div class="metadata-item">
                <span class="metadata-label">EquipmentId:</span>
                <span class="metadata-value">{{ equipment.equipmentId || 'N/A' }}</span>
              </div>
              <div class="metadata-item">
                <span class="metadata-label">AssetId:</span>
                <span class="metadata-value">{{ equipment.assetId || 'N/A' }}</span>
              </div>
              <div class="metadata-item">
                <span class="metadata-label">EquipmentName:</span>
                <span class="metadata-value">{{ equipment.equipmentName || 'N/A' }}</span>
              </div>
              <div class="metadata-item">
                <span class="metadata-label">EquipmentType:</span>
                <span class="metadata-value">{{ equipment.equipmentType || 'N/A' }}</span>
              </div>
              <div class="metadata-item">
                <span class="metadata-label">Manufacturer:</span>
                <span class="metadata-value">{{ equipment.manufacturer || 'N/A' }}</span>
              </div>
              <div class="metadata-item">
                <span class="metadata-label">Model:</span>
                <span class="metadata-value">{{ equipment.model || 'N/A' }}</span>
              </div>
              <div class="metadata-item">
                <span class="metadata-label">SerialNumber:</span>
                <span class="metadata-value">{{ equipment.serialNumber || 'N/A' }}</span>
              </div>
              <div class="metadata-item">
                <span class="metadata-label">Room:</span>
                <span class="metadata-value">{{ equipment.room || 'N/A' }}</span>
              </div>
              <div class="metadata-item">
                <span class="metadata-label">Rack:</span>
                <span class="metadata-value">{{ equipment.rack || 'N/A' }}</span>
              </div>
              <div class="metadata-item">
                <span class="metadata-label">RackUnitPosition:</span>
                <span class="metadata-value">{{ equipment.rackUnitPosition || 'N/A' }}</span>
              </div>
              <div class="metadata-item">
                <span class="metadata-label">IpAddress:</span>
                <span class="metadata-value">{{ equipment.ipAddress || 'N/A' }}</span>
              </div>
              <div class="metadata-item">
                <span class="metadata-label">OperationalStatus:</span>
                <span class="metadata-value">{{ equipment.operationalStatus || 'N/A' }}</span>
              </div>
              <div class="metadata-item">
                <span class="metadata-label">HealthScore:</span>
                <span class="metadata-value">{{ equipment.healthScore || 'N/A' }}</span>
              </div>
              <div class="metadata-item">
                <span class="metadata-label">PowerDraw:</span>
                <span class="metadata-value">{{ equipment.powerDraw || 'N/A' }}</span>
              </div>
              <div class="metadata-item">
                <span class="metadata-label">Temperature:</span>
                <span class="metadata-value">{{ equipment.temperature || 'N/A' }}</span>
              </div>
              <div class="metadata-item">
                <span class="metadata-label">CpuUtilization:</span>
                <span class="metadata-value">{{ equipment.cpuUtilization || 'N/A' }}</span>
              </div>
              <div class="metadata-item">
                <span class="metadata-label">MemoryUtilization:</span>
                <span class="metadata-value">{{ equipment.memoryUtilization || 'N/A' }}</span>
              </div>
              <div class="metadata-item">
                <span class="metadata-label">StorageUtilization:</span>
                <span class="metadata-value">{{ equipment.storageUtilization || 'N/A' }}</span>
              </div>
              <div class="metadata-item">
                <span class="metadata-label">NetworkUtilization:</span>
                <span class="metadata-value">{{ equipment.networkUtilization || 'N/A' }}</span>
              </div>
              <div class="metadata-item">
                <span class="metadata-label">FirmwareVersion:</span>
                <span class="metadata-value">{{ equipment.firmwareVersion || 'N/A' }}</span>
              </div>
              <div class="metadata-item">
                <span class="metadata-label">InstalledDate:</span>
                <span class="metadata-value">{{ equipment.installedDate || 'N/A' }}</span>
              </div>
              <div class="metadata-item">
                <span class="metadata-label">WarrantyExpiration:</span>
                <span class="metadata-value">{{ equipment.warrantyExpiration || 'N/A' }}</span>
              </div>
              <div class="metadata-item">
                <span class="metadata-label">LastMaintenanceDate:</span>
                <span class="metadata-value">{{ equipment.lastMaintenanceDate || 'N/A' }}</span>
              </div>
              <div class="metadata-item">
                <span class="metadata-label">NextMaintenanceDate:</span>
                <span class="metadata-value">{{ equipment.nextMaintenanceDate || 'N/A' }}</span>
              </div>

            </div>
          </div>
        </div>
      </div>

      <!-- Equipments Table -->
      <div v-else-if="viewMode === 'table'" class="equipments-table-container">
        <table class="equipments-table">
          <thead>
            <tr>

              <th @click="handleSort('equipmentId')" class="sortable-header">
                EquipmentId {{ getSortIcon('equipmentId') }}
              </th>
              <th @click="handleSort('assetId')" class="sortable-header">
                AssetId {{ getSortIcon('assetId') }}
              </th>
              <th @click="handleSort('equipmentName')" class="sortable-header">
                EquipmentName {{ getSortIcon('equipmentName') }}
              </th>
              <th @click="handleSort('equipmentType')" class="sortable-header">
                EquipmentType {{ getSortIcon('equipmentType') }}
              </th>
              <th @click="handleSort('manufacturer')" class="sortable-header">
                Manufacturer {{ getSortIcon('manufacturer') }}
              </th>
              <th @click="handleSort('model')" class="sortable-header">
                Model {{ getSortIcon('model') }}
              </th>
              <th @click="handleSort('serialNumber')" class="sortable-header">
                SerialNumber {{ getSortIcon('serialNumber') }}
              </th>
              <th @click="handleSort('room')" class="sortable-header">
                Room {{ getSortIcon('room') }}
              </th>
              <th @click="handleSort('rack')" class="sortable-header">
                Rack {{ getSortIcon('rack') }}
              </th>
              <th @click="handleSort('rackUnitPosition')" class="sortable-header">
                RackUnitPosition {{ getSortIcon('rackUnitPosition') }}
              </th>
              <th @click="handleSort('ipAddress')" class="sortable-header">
                IpAddress {{ getSortIcon('ipAddress') }}
              </th>
              <th @click="handleSort('operationalStatus')" class="sortable-header">
                OperationalStatus {{ getSortIcon('operationalStatus') }}
              </th>
              <th @click="handleSort('healthScore')" class="sortable-header">
                HealthScore {{ getSortIcon('healthScore') }}
              </th>
              <th @click="handleSort('powerDraw')" class="sortable-header">
                PowerDraw {{ getSortIcon('powerDraw') }}
              </th>
              <th @click="handleSort('temperature')" class="sortable-header">
                Temperature {{ getSortIcon('temperature') }}
              </th>
              <th @click="handleSort('cpuUtilization')" class="sortable-header">
                CpuUtilization {{ getSortIcon('cpuUtilization') }}
              </th>
              <th @click="handleSort('memoryUtilization')" class="sortable-header">
                MemoryUtilization {{ getSortIcon('memoryUtilization') }}
              </th>
              <th @click="handleSort('storageUtilization')" class="sortable-header">
                StorageUtilization {{ getSortIcon('storageUtilization') }}
              </th>
              <th @click="handleSort('networkUtilization')" class="sortable-header">
                NetworkUtilization {{ getSortIcon('networkUtilization') }}
              </th>
              <th @click="handleSort('firmwareVersion')" class="sortable-header">
                FirmwareVersion {{ getSortIcon('firmwareVersion') }}
              </th>
              <th @click="handleSort('installedDate')" class="sortable-header">
                InstalledDate {{ getSortIcon('installedDate') }}
              </th>
              <th @click="handleSort('warrantyExpiration')" class="sortable-header">
                WarrantyExpiration {{ getSortIcon('warrantyExpiration') }}
              </th>
              <th @click="handleSort('lastMaintenanceDate')" class="sortable-header">
                LastMaintenanceDate {{ getSortIcon('lastMaintenanceDate') }}
              </th>
              <th @click="handleSort('nextMaintenanceDate')" class="sortable-header">
                NextMaintenanceDate {{ getSortIcon('nextMaintenanceDate') }}
              </th>

            </tr>
          </thead>
          <tbody>
            <tr v-for="equipment in filteredEquipments" :key="equipment.equipmentId" class="equipment-row">
              
              
                      <td class="equipment-id-cell" @click="viewEquipmentDetails(equipment)">{{ equipment.equipmentId }}</td>
                              <td class="$field.name.camel-cell">
                <div class="$field.name.camel-info-table">
                  <span class="$field.name.camel-name-table">{{ equipment.assetId }}</span>
                </div>
              </td>
                              <td class="$field.name.camel-cell">
                <div class="$field.name.camel-info-table">
                  <span class="$field.name.camel-name-table">{{ equipment.equipmentName }}</span>
                </div>
              </td>
                              <td class="$field.name.camel-cell">
                <div class="$field.name.camel-info-table">
                  <span class="$field.name.camel-name-table">{{ equipment.equipmentType }}</span>
                </div>
              </td>
                              <td class="$field.name.camel-cell">
                <div class="$field.name.camel-info-table">
                  <span class="$field.name.camel-name-table">{{ equipment.manufacturer }}</span>
                </div>
              </td>
                              <td class="$field.name.camel-cell">
                <div class="$field.name.camel-info-table">
                  <span class="$field.name.camel-name-table">{{ equipment.model }}</span>
                </div>
              </td>
                              <td class="$field.name.camel-cell">
                <div class="$field.name.camel-info-table">
                  <span class="$field.name.camel-name-table">{{ equipment.serialNumber }}</span>
                </div>
              </td>
                              <td class="$field.name.camel-cell">
                <div class="$field.name.camel-info-table">
                  <span class="$field.name.camel-name-table">{{ equipment.room }}</span>
                </div>
              </td>
                              <td class="$field.name.camel-cell">
                <div class="$field.name.camel-info-table">
                  <span class="$field.name.camel-name-table">{{ equipment.rack }}</span>
                </div>
              </td>
                              <td class="$field.name.camel-cell">
                <div class="$field.name.camel-info-table">
                  <span class="$field.name.camel-name-table">{{ equipment.rackUnitPosition }}</span>
                </div>
              </td>
                              <td class="$field.name.camel-cell">
                <div class="$field.name.camel-info-table">
                  <span class="$field.name.camel-name-table">{{ equipment.ipAddress }}</span>
                </div>
              </td>
                              <td class="$field.name.camel-cell">
                <div class="$field.name.camel-info-table">
                  <span class="$field.name.camel-name-table">{{ equipment.operationalStatus }}</span>
                </div>
              </td>
                              <td class="$field.name.camel-cell">
                <div class="$field.name.camel-info-table">
                  <span class="$field.name.camel-name-table">{{ equipment.healthScore }}</span>
                </div>
              </td>
                              <td class="$field.name.camel-cell">
                <div class="$field.name.camel-info-table">
                  <span class="$field.name.camel-name-table">{{ equipment.powerDraw }}</span>
                </div>
              </td>
                              <td class="$field.name.camel-cell">
                <div class="$field.name.camel-info-table">
                  <span class="$field.name.camel-name-table">{{ equipment.temperature }}</span>
                </div>
              </td>
                              <td class="$field.name.camel-cell">
                <div class="$field.name.camel-info-table">
                  <span class="$field.name.camel-name-table">{{ equipment.cpuUtilization }}</span>
                </div>
              </td>
                              <td class="$field.name.camel-cell">
                <div class="$field.name.camel-info-table">
                  <span class="$field.name.camel-name-table">{{ equipment.memoryUtilization }}</span>
                </div>
              </td>
                              <td class="$field.name.camel-cell">
                <div class="$field.name.camel-info-table">
                  <span class="$field.name.camel-name-table">{{ equipment.storageUtilization }}</span>
                </div>
              </td>
                              <td class="$field.name.camel-cell">
                <div class="$field.name.camel-info-table">
                  <span class="$field.name.camel-name-table">{{ equipment.networkUtilization }}</span>
                </div>
              </td>
                              <td class="$field.name.camel-cell">
                <div class="$field.name.camel-info-table">
                  <span class="$field.name.camel-name-table">{{ equipment.firmwareVersion }}</span>
                </div>
              </td>
                              <td class="$field.name.camel-cell">
                <div class="$field.name.camel-info-table">
                  <span class="$field.name.camel-name-table">{{ equipment.installedDate }}</span>
                </div>
              </td>
                              <td class="$field.name.camel-cell">
                <div class="$field.name.camel-info-table">
                  <span class="$field.name.camel-name-table">{{ equipment.warrantyExpiration }}</span>
                </div>
              </td>
                              <td class="$field.name.camel-cell">
                <div class="$field.name.camel-info-table">
                  <span class="$field.name.camel-name-table">{{ equipment.lastMaintenanceDate }}</span>
                </div>
              </td>
                              <td class="$field.name.camel-cell">
                <div class="$field.name.camel-info-table">
                  <span class="$field.name.camel-name-table">{{ equipment.nextMaintenanceDate }}</span>
                </div>
              </td>
        
            </tr>
          </tbody>
        </table>
      </div>
    </main>
  </div>
</template>

<style scoped>
.equipments-page {
  min-height: 100vh;
  background: var(--color-bg-dark);
  color: var(--color-text-primary);
}

.equipments-header {
  padding: 20px;
}

.header-row {
  display: flex;
  align-items: center;
  justify-content: space-between;
  max-width: 1500px;
  margin: 0 auto;
  gap: 20px;
}

.header-content {
  flex: 1;
  min-width: 0;
}

.header-info {
  width: 100%;
}

.page-title {
  font-size: 1.3rem;
  font-weight: 700;
  margin: 0;
  margin-top: 12px;
  background: linear-gradient(135deg, var(--color-primary), var(--color-primary-dark));
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
}

.title-row {
  display: flex;
  align-items: baseline;
  gap: 16px;
}

.equipments-count-inline {
  color: var(--color-text-muted);
  font-size: 0.9rem;
  font-weight: 400;
  white-space: nowrap;
}

.search-box-header {
  flex: 0 0 300px;
  display: flex;
  justify-content: center;
}

.search-box-header .search-input {
  width: 100%;
  padding: 12px 16px;
  background: var(--color-bg-light);
  border: 1px solid var(--color-border-medium);
  border-radius: 8px;
  color: var(--color-text-primary);
  font-size: 1rem;
  transition: all 0.2s ease;
}

.search-box-header .search-input:focus {
  outline: none;
  border-color: var(--color-primary);
  background: var(--color-bg-light);
  box-shadow: 0 0 0 3px rgba(52, 152, 219, 0.1);
}

.search-box-header .search-input::placeholder {
  color: var(--color-text-placeholder);
}

.controls-container {
  flex: 1;
  display: flex;
  justify-content: flex-end;
  min-width: 0;
}

.equipments-content {
  max-width: 2000px;
  margin: 0 auto;
  padding: 15px 20px;
}

.loading-state,
.error-state,
.empty-state {
  text-align: center;
  padding: 80px 24px;
}

.loading-spinner-large {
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

.error-icon,
.empty-icon {
  font-size: 4rem;
  margin-bottom: 24px;
}

.error-title,
.empty-title {
  font-size: 1.5rem;
  font-weight: 600;
  margin: 0 0 12px 0;
  color: var(--color-text-primary);
}

.error-message,
.empty-message {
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

.equipments-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(252px, 1fr));
  gap: 24px;
}

.equipment-card {
  background: var(--color-bg-medium);
  border: 1px solid var(--color-border-light);
  border-radius: 16px;
  padding: 24px;
  transition: all 0.3s ease;
  cursor: pointer;
}

.equipment-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 12px 32px rgba(0, 0, 0, 0.3);
  border-color: var(--color-primary);
}

.equipment-header {
  display: flex;
  justify-content: center;
  align-items: center;
  margin-bottom: 16px;
}

.equipment-icon {
  font-size: 2.5rem;
}

.equipment-info {
  margin-bottom: 20px;
}

.equipment-name {
  font-size: 1.25rem;
  font-weight: 600;
  margin: 0 0 8px 0;
  color: var(--color-text-primary);
}

.equipment-description {
  color: var(--color-text-secondary);
  margin: 0 0 16px 0;
  line-height: 1.5;
  font-size: 0.9rem;
}

.equipment-metadata {
  display: flex;
  flex-direction: column;
  gap: 4px;
}

.metadata-item {
  display: flex;
  justify-content: space-between;
  font-size: 0.8rem;
}

.metadata-label {
  color: var(--color-text-muted);
}

.metadata-value {
  color: var(--color-text-secondary);
  font-family: monospace;
}

/* Pagination */
.pagination-button {
  background: transparent;
  border: 1px solid var(--color-border-dark);
  color: var(--color-text-primary);
  padding: 8px 16px;
  border-radius: 8px;
  font-weight: 600;
  cursor: pointer;
  transition: all 0.2s ease;
  font-size: 0.9rem;
}

.pagination-button:hover:not(:disabled) {
  border-color: var(--color-text-primary);
  transform: translateY(-1px);
}

.pagination-button:disabled {
  border-color: var(--color-bg-light);
  color: var(--color-text-placeholder);
  cursor: not-allowed;
  transform: none;
}

.pagination-info {
  display: flex;
  align-items: center;
  gap: 16px;
}

.page-numbers {
  display: flex;
  gap: 4px;
}

.page-number {
  background: transparent;
  border: 1px solid var(--color-border-dark);
  color: var(--color-text-primary);
  padding: 6px 10px;
  border-radius: 6px;
  cursor: pointer;
  transition: all 0.2s ease;
  font-size: 0.8rem;
}

.page-number:hover {
  border-color: var(--color-primary);
  background: rgba(52, 152, 219, 0.1);
  color: var(--color-primary);
}

.page-number.active {
  background: linear-gradient(135deg, var(--color-primary), var(--color-primary-dark));
  border-color: var(--color-primary);
  color: var(--color-text-primary);
}

.toggle-view-button {
  background: var(--color-bg-light);
  border: 1px solid var(--color-border-dark);
  color: var(--color-text-primary);
  padding: 12px 16px;
  border-radius: 8px;
  font-weight: 500;
  font-size: 0.9rem;
  cursor: pointer;
  transition: all 0.2s ease;
  margin-right: 16px;
}

.toggle-view-button:hover {
  border-color: var(--color-primary);
  background: rgba(52, 152, 219, 0.1);
  color: var(--color-primary);
}

.dark-mode-toggle-button {
  background: var(--color-bg-light);
  border: 1px solid var(--color-border-dark);
  color: var(--color-text-primary);
  padding: 12px 16px;
  border-radius: 8px;
  font-weight: 500;
  font-size: 0.9rem;
  cursor: pointer;
  transition: all 0.2s ease;
  margin-right: 16px;
}

.dark-mode-toggle-button:hover {
  border-color: var(--color-primary);
  background: rgba(52, 152, 219, 0.1);
  color: var(--color-primary);
}

/* Table Styles */
.equipments-table-container {
  background: var(--color-bg-medium);
  border-radius: 16px;
  overflow: hidden;
  border: 1px solid var(--color-border-light);
}

.equipments-table {
  width: 100%;
  border-collapse: collapse;
  border-spacing: 0;
}

.equipments-table th {
  background: var(--color-bg-light);
  color: var(--color-text-primary);
  padding: 16px 20px;
  text-align: center;
  font-weight: 600;
  font-size: 0.9rem;
  border-bottom: 1px solid var(--color-border-light);
}

.equipments-table th:first-child,
.equipments-table td:first-child {
  width: 140px;
  min-width: 140px;
  max-width: 140px;
}

.sortable-header {
  cursor: pointer;
  user-select: none;
  transition: background-color 0.2s ease;
}

.sortable-header:hover {
  background: rgba(52, 152, 219, 0.1);
}

.equipment-row {
  transition: background-color 0.2s ease;
}

.equipment-row:hover {
  background: var(--color-bg-light);
}

.equipments-table td {
  padding: 4px 4px;
  border-bottom: 1px solid var(--color-border-light);
  color: var(--color-text-primary);
  font-size: 0.9rem;
  vertical-align: middle;
  text-align: center;
}

.equipment-info-table {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 6px;
}

.equipment-icon-small {
  font-size: 1.5rem;
}

.equipment-name-table {
  font-weight: 600;
  color: var(--color-text-primary);
}

.equipment-id-cell {
  font-family: monospace;
  color: var(--color-primary) !important;
  cursor: pointer;
  font-weight: 500;
}

.equipment-id-cell:hover {
  color: var(--color-primary-dark);
}

.page-size-selector {
  display: flex;
  align-items: center;
  margin-left: 16px;
  font-size: 0.9rem;
}

.page-size-select {
  background: var(--color-bg-light);
  border: 1px solid var(--color-border-dark);
  color: var(--color-text-primary);
  padding: 6px 10px;
  border-radius: 6px;
  font-size: 0.85rem;
  cursor: pointer;
  transition: all 0.2s ease;
}

.page-size-select:focus {
  outline: none;
  border-color: var(--color-primary);
  background: var(--color-bg-light);
}

.page-size-select:hover {
  border-color: var(--color-text-secondary);
}

@keyframes spin {
  0% { transform: rotate(0deg); }
  100% { transform: rotate(360deg); }
}

@media (max-width: 768px) {
  .header-content {
    flex-direction: column;
    gap: 16px;
    align-items: stretch;
  }
  
  .equipments-grid {
    grid-template-columns: 1fr;
  }
  
  .page-title {
    font-size: 1.75rem;
  }
  
  .pagination-info {
    order: -1;
  }
  
  .page-numbers {
    flex-wrap: wrap;
    justify-content: center;
  }
}
</style>
