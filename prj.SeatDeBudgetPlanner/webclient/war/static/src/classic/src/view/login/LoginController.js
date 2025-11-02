/**
 * Login Controller
 *
 * @author vivek.gn
 * @since 7/29/2019
 */
Ext.define('SDBP.view.login.LoginController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdbpLoginController',


	uses: [
		'BC.EnumMetadata',
		'BC.utils.RequestUtils',
		'SDBP.modelGen.session.UserLoginPossibilityOTOModel'
	],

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
					 * @type {SDBP.session.UserLoginDataOTO}
					 */
					const data = result.data;
					let userRoles = [],
						userRoleName = SDBP.modelGen.session.UserLoginPossibilityOTOModel.metadata.userRole.name,
						i = data.userLoginPossibilityList.length;

					while (i--) {
						userRoles[i] = data.userLoginPossibilityList[i][userRoleName];
					}

					if (data.userLoginPossibilityList.length === 1) {
						vm.set('currentUserRole', userRoles[0]);
						vm.set('comboReadOnly', true);
					}
					vm.getStore('loginPossibilitiesStore').loadData(userRoles);
					vm.set('currentLanguage', data.language);
					vm.getStore('languageStore').loadData(data.availableLanguageList);

					vm.set('disclaimer', data.disclaimer);

				}
			}).always(function () {
			dlg.setLoading(false)
		}).done();
	},


	onLoginClick: function () {

		Ext.get('loading').setOpacity(1).show();

		var view = this.getView(),
			params = {
				userRole: this.getViewModel().get('currentUserRole'),
				language: this.getViewModel().get('currentLanguage'),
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
					view.destroy();
					// result.data.userActionPermissions.themeSwitchingPermissionLevel = (BC.isDevelopMode)
					// 	? BC.EnumMetadata.permissionLevel.constants.ENABLED.name
					// 	: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name;
					window.location.reload();
					//SDBP.getApplication().launchMain(result.data);
				}
			})
			.done();
	},

	onAfterRender: function () {
		Ext.get('loading').fadeOut({
			duration: 1000
		});
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onClose: function (component, e) {
		this.getView().destroy();
	}

});