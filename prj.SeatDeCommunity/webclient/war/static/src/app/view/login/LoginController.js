/**
 * Login controller.
 *
 * @author jan.milota
 * @since 17.02.2016
 */
Ext.define('SDSC.view.login.LoginController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscLoginController',

	uses: [
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'SDSC.modelGen.session.UserLoginPossibilityOTOModel'
	],

	onLoginClick: function () {

		Ext.get('loading').setOpacity(1).show();

		var view = this.getView(),
			m = SDSC.modelGen.session.UserLoginPossibilityOTOModel.metadata,
			userRoleSelection = this.getViewModel().get('currentUserRole'),
			params = {
				userRole: BC.utils.RecordUtils.idOf(userRoleSelection.get(m.userRole.name)),
				department: BC.utils.RecordUtils.idOf(userRoleSelection.get(m.department.name)),
				forceLogout: true
			};

		BC.utils.RequestUtils
			.ajax({
				url: 'login/login.json',
				method: 'POST',
				params: params
			})
			.then(function (result) {
				if (result.success) {
					window.location.reload();
				}
			})
			.done();
	},

	/**
	 * @param {Ext.Component} dlg
	 */
	onShow: function (dlg) {
		var vm = this.getViewModel();

		dlg.setMasked(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'login/readUserLoginPossibilities.json',
				params: {
					tContext: vm.get('tContext')
				}
			})
			.then(function (result) {
				if (result.success) {
					var data = result.data;

					vm.getStore('loginPossibilitiesStore').loadData(data);
					if (data.length === 1) {
						vm.set('currentUserRole', Ext.create('SDSC.modelGen.session.UserLoginPossibilityOTOModel', data[0]));
						vm.set('comboReadOnly', true);
					}
				}
			}).always(function () {
			dlg.setMasked(false)
		}).done();
	},

	onAfterRender: function () {
		Ext.get('loading').fadeOut({
			duration: 1000
		});
	}
});