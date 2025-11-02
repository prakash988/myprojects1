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
		'PSAFS.view.dashboard.ContactPortlet',
		'PSAFS.view.dashboard.CustomerUserEmployeeCertificatePortlet',
		'PSAFS.view.dashboard.CustomerContactPersonPortlet',
		'PSAFS.view.dashboard.CustomerUsersPortlet',
		'PSAFS.view.dashboard.NewsPortlet',
		'PSAFS.view.dashboard.CustomerCurrentContractPortlet',
		'PSAFS.view.dashboard.DashboardTabController',
		'PSAFS.view.dashboard.DashboardTabViewModel',
		'PSAFS.view.dashboard.ContactPortletController',
		'PSAFS.view.dashboard.ContactPortletViewModel',
		'PSAFS.view.dashboard.CustomerPerformancePortlet',
		'PSAFS.view.dashboard.CustomerContractPortlet',
		'PSAFS.view.dashboard.CarBonusPortlet'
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
				var parts = {},
					cPortletTypes = PSAFS.EnumMetadata.session.PortletType.constants;

				parts[cPortletTypes.CUSTOMERS.name] = 'psafsCustomerPortlet';
				parts[cPortletTypes.CONTACTS.name] = 'psafsContactPortlet';
				parts[cPortletTypes.CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATES.name] = 'psafsCustomerUserEmployeeCertificatePortlet';
				parts[cPortletTypes.NEWS.name] = 'psafsNewsPortlet';
				parts[cPortletTypes.CUSTOMER_CURRENT_CONTRACT.name] = 'psafsCustomerCurrentContractPortlet';
				parts[cPortletTypes.SYSTEM_CONTACT_PERSONS.name] = 'psafsCustomerContactPersonPortlet';
				parts[cPortletTypes.CUSTOMER_USERS.name] = 'psafsCustomerUsersPortlet';
				parts[cPortletTypes.CUSTOMER_PERFORMANCE.name] = 'psafsCustomerPerformancePortlet';
				parts[cPortletTypes.CUSTOMER_CONTRACTS.name] = 'psafsCustomerContractPortlet';
				parts[cPortletTypes.CAR_BONUS_APPLICATIONS.name] = 'psafsCarBonusPortlet';

				return parts;
			}
		}
	],

	listeners: {
		render: 'onRender'
	}
});