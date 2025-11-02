/**
 * PSAFS implementation of Login controller for login and role dialog
 *
 * @author adam.dressler
 * @since 26.09.2017
 */
Ext.define('PSAFS.view.login.LoginController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsLoginController',

	requires: [
		'BC.utils.RequestUtils',
		'PSAFS.i18n'
	],

	/**
	 * @param {Ext.Component} component
	 */
	onBeforeRender: function (component) {
		Ext.get('loading').fadeOut({
			duration: 100
		});
	},


	/**
	 * @param {Ext.Component} dlg
	 */
	onShow: function (dlg) {
		var vm = this.getViewModel();

		dlg.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'login/readUserLoginData.json',
				params: {
					tContext: vm.get('tContext')
				}
			})
			.then(function (result) {
				if (result.success) {
					/**
					 * @type {PSAFS.session.UserLoginDataOTO}
					 */
					var data = result.data;

					vm.getStore('roleStore').loadData(data.userLoginPossibilityList);
					vm.set('corruptedUserRoles', data.corruptedUserLoginPossibilityList);
					vm.set('invalidUserRoles', data.invalidUserLoginPossibilityList)
				}
			}).always(function () {
			dlg.setLoading(false)
		}).done();
	},

	getUserSessionInfo: function () {
		var me = this;

		BC.utils.RequestUtils
			.ajax({
				url: 'login/readUserSessionInfo.json'
			})
			.then(function (result) {
				if (result.success) {
					/**
					 * @type{PSAFS.session.UserSessionInfoOTO}
					 */
					var data = result.data;
					window.location.reload();
				}
			})
			.done();
	},


	onLoginClick: function () {

		var me = this,
			vm = this.getViewModel();
		BC.utils.RequestUtils
			.ajax({
				method: "POST",
				url: 'login/login.json',
				params: {
					userId: vm.get('userId'),
					marketId: vm.get('userRoleSelection.marketId'),
					mandant: vm.get('userRoleSelection.mandant.id'),
					dealerId: vm.get('userRoleSelection.dealerId'),
					userRole: vm.get('userRoleSelection.userRole.id'),
				}
			})
			.then(function (result) {
				if (result.success) {
					me.getUserSessionInfo();
				}
			})
			.done();

	},

});