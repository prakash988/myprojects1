/**
 * Dashboard
 *
 * @author Sreeraj Rajappan
 * @since 06-07-2017
 */
Ext.define('PSAFS.view.dashboard.DashboardTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsDashboardTab',

	requires: [
		'BC.component.dashboard.Dashboard',
		'PSAFS.EnumMetadata',
		'PSAFS.view.customer.CustomerDetailTab',
		'PSAFS.view.dashboard.CustomerPortlet', // It is already used
		'PSAFS.view.dashboard.DashboardTabController',
		'PSAFS.view.dashboard.DashboardTabViewModel',
		'PSAFS.view.dashboard.ContactPortletController',
		'PSAFS.view.dashboard.ContactPortletViewModel',
		'PSAFS.view.dashboard.ProtocolOverviewPortlet',
		'PSAFS.view.dashboard.protocolRequestOverview.ProtocolRequestOverviewPortlet',
		'PSAFS.view.dashboard.protocolRequestResponsibilityOverview.ProtocolRequestResponsibilityOverviewPortlet',
		'PSAFS.view.dashboard.financialApproval.FinancialApprovalPortlet'
	],

	viewModel: {
		type: 'psafsDashboardTabViewModel'
	},

	controller: 'psafsDashboardTabController',

	getCustomerDetailsTabConfig: function () {
		return {
			xtype: 'psafsCustomerDetailTab'
		};
	},

	title: 'Home',

	layout: 'fit',

	bodyPadding: '0 0 0 7',

	items: [
		{
			xtype: 'bcDashboard',
			reference: 'dashboard',
			maxColumns: 3,
			useAbsoluteColumnWidths: false,
			border: false,

			parts: function () {
				const parts = {},
					cPortletTypes = PSAFS.EnumMetadata.session.PortletType.constants;

				parts[cPortletTypes.CUSTOMERS.name] = 'psafsCustomerPortlet';
				parts[cPortletTypes.PROTOCOLS.name] = 'psafsProtocolOverviewPortlet';
				parts[cPortletTypes.PROTOCOL_REQUESTS.name] = 'psafsProtocolRequestOverviewPortlet';
				parts[cPortletTypes.PROTOCOL_REQUEST_RESPONSIBILITY.name] = 'psafsProtocolRequestResponsibilityOverviewPortlet';
				parts[cPortletTypes.FINANCIAL_APPROVALS.name] = 'psafsFinancialApprovalPortlet';
				//	parts[PSAFS.EnumMetadata.session.PortletType.constants.CUSTOMER_PERFORMANCE.name] = 'psafsCustomerPerformancePortlet';

				return parts;
			}
		}
	],

	listeners: {
		render: 'onRender'
	}
});