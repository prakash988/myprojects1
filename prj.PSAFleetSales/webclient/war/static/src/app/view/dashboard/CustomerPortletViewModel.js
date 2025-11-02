/**
 * KundePortlet ViewModel
 *
 * @author Sreeraj Rajappan
 * @since 02-11-2017
 */
Ext.define('PSAFS.view.dashboard.CustomerPortletViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerPortletViewModel',

	requires: [
		'BC.EnumMetadata',
		'BC.store.KeyValueStore',
		'PSAFS.i18n'
	],

	uses: [
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.customer.CustomerOverviewItemOTOModel',
		'PSAFS.modelGen.customer.CustomerOverviewOTOModel'
	],

	stores: {
		overviewUsersStore: {
			type: 'bcKeyValueStore',
			url: 'customer/readCustomerOverviewUsers.json',
			proxy: {
				extraParams: {
					mandantContext: BC.User.mandantContext
				}
			}
		}
	},

	formulas: {

		salesAreaResponsibleUserHidden: {

			get: function (get) {
				/**
				 * @type {PSAFS.customer.CustomerOverviewOTO} customerPortletData
				 */
				var customerPortletData = get('customerPortletData');

				if (Ext.isObject(customerPortletData)) {
					return customerPortletData.customerOverviewForOtherUsersPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name &&
						!customerPortletData.dealerUserContext
				}
			}
		},

		customersCountFieldLabel: {
			bind: '{customerPortletData}',
			get: function (customerPortletData) {

				if (Ext.isObject(customerPortletData)) {
					return customerPortletData.dealerUserContext ? PSAFS.i18n.text.customer.dealerusercontext.overview.item.field.label.CUSTOMERS
						: PSAFS.i18n.text.customer.overview.item.field.label.CUSTOMERS;
				}
			}
		},

		prospectiveCustomersCountFieldLabel: {
			bind: '{customerPortletData}',
			get: function (customerPortletData) {

				if (Ext.isObject(customerPortletData)) {
					return customerPortletData.dealerUserContext ? PSAFS.i18n.text.customer.dealerusercontext.overview.item.field.label.PROSPECTIVECUSTOMERS
						: PSAFS.i18n.text.customer.overview.item.field.label.PROSPECTIVECUSTOMERS;
				}

			}
		},

		formerCustomersCountFieldLabel: {
			bind: '{customerPortletData}',
			get: function (customerPortletData) {

				if (Ext.isObject(customerPortletData)) {
					return customerPortletData.dealerUserContext ? PSAFS.i18n.text.customer.dealerusercontext.overview.item.field.label.FORMERCUSTOMER
						: PSAFS.i18n.text.customer.overview.item.field.label.FORMERCUSTOMER;
				}

			}
		},

		customersBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.customer.CustomerOverviewOTOModel.metadata.customers.name + '.' + PSAFS.modelGen.customer.CustomerOverviewItemOTOModel.metadata.viewCustomerOverviewItemPermissionLevel.name,
			'customerPortletData'
		),

		prospectiveCustomersBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.customer.CustomerOverviewOTOModel.metadata.prospectiveCustomers.name + '.' + PSAFS.modelGen.customer.CustomerOverviewItemOTOModel.metadata.viewCustomerOverviewItemPermissionLevel.name,
			'customerPortletData'
		),

		formerCustomersBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.customer.CustomerOverviewOTOModel.metadata.formerCustomers.name + '.' + PSAFS.modelGen.customer.CustomerOverviewItemOTOModel.metadata.viewCustomerOverviewItemPermissionLevel.name,
			'customerPortletData'
		)

	},

	data: {
		directCare: true,
		customerPortletData: null,
		onlyDirectCustomerCare: null,
		defaultView: true,
		salesAreaResponsibleUserId: null,
		firstInit: true
	}
});