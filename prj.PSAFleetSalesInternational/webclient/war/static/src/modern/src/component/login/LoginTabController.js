/**
 * Login Tab Controller
 *
 * @author bretislav.kindl
 * @since 11.08.2022
 */
Ext.define('PSAFS.component.login.LoginTabController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsLoginTabController',

	requires: [
		'BC.utils.RequestUtils',
		'PSAFS.component.button.ButtonTemplate'
	],

	onRefresh: function () {
		var vm = this.getViewModel(),
			me = this,
			v = this.getView();

		v.setMasked(true);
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

					// vm.set('corruptedUserRoles', data.corruptedUserLoginPossibilityList);
					// vm.set('invalidUserRoles', data.invalidUserLoginPossibilityList);

					let newItems = [];
					data.userLoginPossibilityList.forEach((login) => {
						let newItem = {
							xtype: 'psafsButtonTemplate',
							data: login,
							// text: login.text,
							handler: function () {
								me.onLoginClick(login);
							}
						};
						newItems.push(newItem);
					})

					v.removeAll();
					v.add(newItems);
				}
			}).always(function () {
			v.setMasked(false);
		}).done();
	},

	/**
	 * @param {PSAFS.session.UserLoginPossibilityOTO} login
	 */
	onLoginClick: function (login) {
		var me = this,
			v = this.getView(),
			vm = this.getViewModel();
		v.setMasked(true);
		BC.utils.RequestUtils
			.ajax({
				method: "POST",
				url: 'login/login.json',
				params: {
					userId: vm.get('userId'),
					marketId: login.marketId,
					mandant: login.mandant,
					dealerId: login.dealerId,
					userRole: login.userRole.id,
				}
			})
			.then(function (result) {
				if (result.success) {
					window.location.reload();
				}
			}).always(function () {
			v.setMasked(false);
		}).done();
	},
});