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

		responsibleKamUserHidden: {

			get: function (get) {
				/**
				 * @type {PSAFS.customer.CustomerOverviewOTO} customerPortletData
				 */
				var customerPortletData = get('customerPortletData');

				if (Ext.isObject(customerPortletData)) {
					return customerPortletData.customerOverviewForOtherUsersPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name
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
		responsibleKamUserId: null,
		firstInit: true
	}
});