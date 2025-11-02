/**
 * CustomerPersonContactConsentSubTabController
 *
 * @author Sreeraj Rajappan
 * @since 31-01-2018
 */
Ext.define('PSAFS.view.common.partner.CustomerPersonContactConsentSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsCustomerPersonContactConsentSubTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.EnumMetadata'
	],

	onRender: function () {
		var vm = this.getViewModel();

		this.onRefresh(function () {
			// Link to the data invoking all necessary bindings
			vm.linkTo('dialogRecord', '{dialogRecord}');
		});

	},

	onRefresh: function () {
	}
});