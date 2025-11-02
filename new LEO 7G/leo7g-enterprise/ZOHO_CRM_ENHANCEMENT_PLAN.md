# Zoho CRM-Inspired Enhancement Plan for LEO 7G

## Overview
This document outlines the implementation plan to enhance LEO 7G's CRM functionality with features and UI patterns inspired by Zoho CRM's Next-Gen UI.

---

## Key Features to Implement

### 1. **Left Sidebar Navigation** ✅ Priority: HIGH
**Zoho Feature:** Navigation moved from top to left side for better space utilization

**Implementation:**
- Create vertical left sidebar with all CRM modules
- Organize modules by category (Leads, Contacts, Deals, Tasks, etc.)
- Add collapsible sections for better organization
- Include module icons for quick visual identification
- Add secondary sidebar for configuration shortcuts

**Components to Create:**
- `CRMSidebar.tsx` - Main left navigation
- `ModuleList.tsx` - Collapsible module groups
- `QuickActions.tsx` - Floating action buttons

---

### 2. **Multiple View Types** ✅ Priority: HIGH

#### a) List View (Default)
- Traditional table layout with columns
- Row actions (edit, delete, clone)
- Bulk selection with checkboxes
- Column sorting and filtering

#### b) Grid View (Kanban)
- Card-based layout for visual management
- Drag-and-drop between stages
- Quick edit on cards
- Color-coded by status/priority

#### c) Timeline View
- Chronological view of records by date
- Day/Week/Month/Quarter views
- Visual timeline with milestones
- Drag to reschedule

#### d) Chart View
- Inline data visualization
- Bar charts, pie charts, line graphs
- Filter and drill-down capabilities
- Export chart as image

**Components to Create:**
- `ListView.tsx` - Table with advanced features
- `GridView.tsx` - Kanban board layout
- `TimelineView.tsx` - Calendar-style timeline
- `ChartView.tsx` - Inline analytics
- `ViewSwitcher.tsx` - Toggle between views

---

### 3. **Advanced Filtering System** ✅ Priority: HIGH

**Features:**
- Filter by multiple fields simultaneously
- Date range selectors
- Dropdown filters for status, assigned user, priority
- Number range filters (deal value, etc.)
- Save custom filter presets
- Quick filter chips at top

**Components:**
- `FilterPanel.tsx` - Advanced filter sidebar
- `FilterChip.tsx` - Active filter badges
- `SavedFilters.tsx` - Custom filter management

---

### 4. **Interactions Tab** ✅ Priority: MEDIUM

**Zoho Feature:** Chronological view of all customer interactions across channels

**Implementation:**
- Show emails, calls, meetings, notes in single timeline
- Filter by interaction type
- Add new interactions inline
- Link interactions to deals/contacts
- Show interaction history on contact detail page

**Components:**
- `InteractionsTimeline.tsx`
- `InteractionCard.tsx`
- `AddInteraction.tsx`

---

### 5. **Dark Mode Support** ✅ Priority: MEDIUM

**Features:**
- Night Mode: Dark theme for low-light environments
- Day Mode: Light theme for bright environments
- Auto Mode: Follow system preferences
- Smooth transition animations
- Save user preference

**Implementation:**
- Already have `next-themes` installed
- Create dark mode variants for all CRM components
- Add theme toggle in header
- Store preference in user settings

---

### 6. **Team Modules & Collaboration** ✅ Priority: HIGH

**Zoho Feature:** Separate modules for different teams (Sales, Marketing, Legal, Operations)

**Implementation:**
- Create "Teamspaces" concept
- Each team has dedicated modules
- Team-specific workflows and automations
- Permission-based access control
- Folder organization within teamspaces

**Database Schema:**
```prisma
model Teamspace {
  id          String   @id @default(cuid())
  name        String
  description String?
  color       String?  // Team color
  icon        String?
  createdAt   DateTime @default(now())
  updatedAt   DateTime @updatedAt
  
  modules     TeamModule[]
  members     TeamMember[]
  folders     TeamFolder[]
}

model TeamModule {
  id           String   @id @default(cuid())
  name         String
  type         String   // leads, deals, tasks, custom
  teamspaceId  String
  folderId     String?
  permissions  Json
  settings     Json
  
  teamspace    Teamspace @relation(fields: [teamspaceId], references: [id])
  folder       TeamFolder? @relation(fields: [folderId], references: [id])
}

model TeamFolder {
  id           String   @id @default(cuid())
  name         String
  teamspaceId  String
  parentId     String?
  
  teamspace    Teamspace @relation(fields: [teamspaceId], references: [id])
  parent       TeamFolder? @relation("FolderHierarchy", fields: [parentId], references: [id])
  children     TeamFolder[] @relation("FolderHierarchy")
  modules      TeamModule[]
}
```

**Components:**
- `TeamspaceSelector.tsx`
- `TeamModuleGrid.tsx`
- `TeamFolderTree.tsx`
- `TeamMemberManager.tsx`

---

### 7. **Connected Records** ✅ Priority: MEDIUM

**Zoho Feature:** Link records between different modules for unified view

**Implementation:**
- Visual connection between Contact → Deal → Task
- Show related records in sidebar
- Quick create related records
- Connection visualization graph
- Auto-suggest related records

**Components:**
- `RelatedRecords.tsx`
- `RecordConnections.tsx`
- `ConnectionGraph.tsx`

---

### 8. **Quick Actions & Configuration Shortcuts** ✅ Priority: HIGH

**Features:**
- Right-click context menus on records
- Quick edit modal (no page navigation)
- Inline editing in list view
- Bulk actions (assign, delete, update status)
- Module configuration from sidebar (no need to go to settings)

**Components:**
- `ContextMenu.tsx`
- `QuickEditModal.tsx`
- `InlineEditor.tsx`
- `BulkActions.tsx`

---

### 9. **Enhanced Module Permissions** ✅ Priority: MEDIUM

**Features:**
- Module-level permissions (view, create, edit, delete)
- Record-level sharing rules
- Field-level permissions
- Team module admin roles
- Permission inheritance

**Components:**
- `PermissionManager.tsx`
- `SharingRules.tsx`
- `RoleAssignment.tsx`

---

### 10. **Aggregate Values & Analytics** ✅ Priority: LOW

**Zoho Feature:** Show sum, average, count for numeric columns

**Implementation:**
- Footer row with aggregate functions
- Select columns to aggregate
- Real-time calculation as filters change
- Export aggregates with data

**Components:**
- `AggregateFooter.tsx`
- `ColumnAggregator.tsx`

---

## Design System (Zoho-Inspired)

### Color Palette
```css
/* Primary Colors */
--zoho-primary: #5B89F5;      /* Blue - Primary actions */
--zoho-primary-dark: #4A75D9;
--zoho-primary-light: #E3EEFF;

/* Accent Colors */
--zoho-success: #2ECC71;       /* Green - Success states */
--zoho-warning: #F39C12;       /* Orange - Warnings */
--zoho-danger: #E74C3C;        /* Red - Errors/Delete */
--zoho-info: #3498DB;          /* Light Blue - Info */

/* Neutral Colors (Light Mode) */
--zoho-bg-primary: #FFFFFF;
--zoho-bg-secondary: #F8F9FB;
--zoho-bg-tertiary: #ECEFF4;
--zoho-border: #E0E6ED;
--zoho-text-primary: #2C3E50;
--zoho-text-secondary: #7F8C9A;

/* Dark Mode */
--zoho-dark-bg-primary: #1E2228;
--zoho-dark-bg-secondary: #2A2F38;
--zoho-dark-bg-tertiary: #363C47;
--zoho-dark-border: #404754;
--zoho-dark-text-primary: #E8EAED;
--zoho-dark-text-secondary: #A8ADB7;

/* Sidebar */
--zoho-sidebar-bg: #2A2F38;
--zoho-sidebar-hover: #363C47;
--zoho-sidebar-active: #5B89F5;
--zoho-sidebar-text: #E8EAED;
```

### Typography
```css
/* Font Family */
font-family: 'Inter', -apple-system, BlinkMacSystemFont, 'Segoe UI', sans-serif;

/* Font Sizes */
--text-xs: 0.75rem;    /* 12px */
--text-sm: 0.875rem;   /* 14px */
--text-base: 1rem;     /* 16px */
--text-lg: 1.125rem;   /* 18px */
--text-xl: 1.25rem;    /* 20px */
--text-2xl: 1.5rem;    /* 24px */
--text-3xl: 1.875rem;  /* 30px */
```

### Spacing
```css
--spacing-1: 0.25rem;   /* 4px */
--spacing-2: 0.5rem;    /* 8px */
--spacing-3: 0.75rem;   /* 12px */
--spacing-4: 1rem;      /* 16px */
--spacing-6: 1.5rem;    /* 24px */
--spacing-8: 2rem;      /* 32px */
```

### Component Patterns

#### Sidebar Navigation
- Width: 240px (expanded), 64px (collapsed)
- Module items: 40px height
- Hover effect: Background color change + left border
- Active state: Blue background + white text
- Icons: 20x20px

#### Cards
- Border radius: 8px
- Shadow: 0 1px 3px rgba(0,0,0,0.1)
- Padding: 16px
- Hover: Lift effect with shadow increase

#### Buttons
- Primary: Blue background, white text, 6px radius
- Secondary: White background, border, blue text
- Danger: Red background, white text
- Sizes: sm (32px), md (40px), lg (48px)

#### Tables
- Row height: 48px
- Zebra striping on hover
- Sticky header
- Action column on right
- Selection column on left

---

## Implementation Phases

### Phase 1: Core Layout (Week 1)
- ✅ Create left sidebar navigation
- ✅ Implement view switcher (List/Grid/Timeline/Chart)
- ✅ Build filter panel
- ✅ Add dark mode support

### Phase 2: Advanced Views (Week 2)
- ✅ Grid view (Kanban board)
- ✅ Timeline view
- ✅ Chart view with inline analytics
- ✅ Quick actions and context menus

### Phase 3: Collaboration Features (Week 3)
- ✅ Teamspaces implementation
- ✅ Team modules
- ✅ Connected records
- ✅ Interactions timeline

### Phase 4: Permissions & Polish (Week 4)
- ✅ Module permissions system
- ✅ Sharing rules
- ✅ Aggregate values
- ✅ Performance optimization
- ✅ Mobile responsiveness

---

## Technical Stack

### Frontend
- **Framework:** Next.js 15 with App Router
- **UI Components:** Radix UI + Custom Zoho-style components
- **Styling:** Tailwind CSS with custom Zoho theme
- **State Management:** React Context + Zustand
- **Drag & Drop:** @dnd-kit/core
- **Charts:** Recharts or Chart.js
- **Date Handling:** date-fns

### Backend APIs
- **CRM Leads:** `/api/crm/leads`
- **CRM Contacts:** `/api/crm/contacts`
- **CRM Deals:** `/api/crm/deals`
- **CRM Tasks:** `/api/crm/tasks`
- **Teamspaces:** `/api/crm/teamspaces`
- **Interactions:** `/api/crm/interactions`
- **Analytics:** `/api/crm/analytics`

---

## Components to Create

### Layout Components
1. `CRMLayout.tsx` - Main CRM page layout
2. `CRMSidebar.tsx` - Left navigation sidebar
3. `CRMHeader.tsx` - Top header with search, filters, actions
4. `ViewContainer.tsx` - Container for different view types

### View Components
5. `ListView.tsx` - Traditional table view
6. `GridView.tsx` - Kanban board view
7. `TimelineView.tsx` - Calendar timeline view
8. `ChartView.tsx` - Data visualization view
9. `ViewSwitcher.tsx` - Toggle between views

### Data Components
10. `DataTable.tsx` - Advanced table with sorting, filtering
11. `KanbanBoard.tsx` - Drag-drop kanban
12. `TimelineCalendar.tsx` - Calendar component
13. `ChartWidget.tsx` - Reusable chart component

### Filter Components
14. `FilterPanel.tsx` - Advanced filter sidebar
15. `FilterChip.tsx` - Active filter badges
16. `DateRangeFilter.tsx` - Date range selector
17. `MultiSelectFilter.tsx` - Multi-select dropdown

### Interaction Components
18. `InteractionsTimeline.tsx` - All interactions view
19. `InteractionCard.tsx` - Single interaction display
20. `AddInteraction.tsx` - Create new interaction

### Team Components
21. `TeamspaceSelector.tsx` - Switch between teamspaces
22. `TeamModuleGrid.tsx` - Module organization
23. `TeamFolderTree.tsx` - Folder hierarchy
24. `TeamMemberCard.tsx` - Team member display

### Action Components
25. `QuickActions.tsx` - Floating action button
26. `ContextMenu.tsx` - Right-click menu
27. `BulkActions.tsx` - Multi-record actions
28. `QuickEditModal.tsx` - Inline editing modal

### Utility Components
29. `SearchBar.tsx` - Global CRM search
30. `ThemeToggle.tsx` - Dark/Light mode switch
31. `AggregateFooter.tsx` - Column aggregations
32. `RelatedRecords.tsx` - Linked records sidebar

---

## Routes Structure

```
/crm
  /dashboard          - CRM overview dashboard
  /leads              - Leads management
    /[id]            - Lead detail page
  /contacts           - Contacts management
    /[id]            - Contact detail page
  /deals              - Deals/Opportunities
    /[id]            - Deal detail page
  /tasks              - Tasks management
  /calendar           - Calendar view
  /reports            - Analytics & reports
  /teamspaces         - Team collaboration
    /[id]            - Teamspace detail
  /settings           - CRM settings
```

---

## Next Steps

1. ✅ Create CRM layout with left sidebar
2. ✅ Build view switcher and list view
3. ✅ Implement filtering system
4. ✅ Add dark mode support
5. ⏳ Create grid/kanban view
6. ⏳ Implement timeline view
7. ⏳ Build interactions timeline
8. ⏳ Add teamspaces functionality

---

## Success Metrics

- **Performance:** Page load < 2 seconds
- **Usability:** < 3 clicks to any action
- **Responsiveness:** Works on mobile/tablet/desktop
- **Accessibility:** WCAG 2.1 AA compliance
- **User Satisfaction:** Intuitive navigation, reduced learning curve

---

*Last Updated: October 15, 2025*
*Status: Planning Complete - Ready for Implementation*
