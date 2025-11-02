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
		'PSAFS.i18n'
	],

	onBeforeRender: function () {
		Ext.get('loading').fadeOut({
			duration: 100
		});

		var vm = this.getViewModel();
		vm.set('defaultLogin', {
			name: BC.loginDefaultUserName,
			password: BC.loginDefaultUserPswd
		});

		vm.set('userRoleComboCls', 'neutralComboCls');

		vm.set('name', BC.loginDefaultUserName);
		vm.set('password', BC.loginDefaultUserPswd);

		if (!BC.loginMandant) {
			vm.set('loginFieldLabel', 'Login-Name');
		}

		if (BC.loginMandant === 'CITROEN') {
			vm.set('loginFieldLabel', PSAFS.i18n.keys.customer.field.label.BUSINESSCUSTOMERNUMBER.de_DE_C);
		}
		if (BC.loginMandant === 'DS') {
			vm.set('loginFieldLabel', PSAFS.i18n.keys.customer.field.label.BUSINESSCUSTOMERNUMBER.de_DE_D);
		}
		if (BC.loginMandant === 'PEUGEOT') {
			vm.set('loginFieldLabel', PSAFS.i18n.keys.customer.field.label.BUSINESSCUSTOMERNUMBER.de_DE_P);
		}
		//}
	},

	onLoginClick: function () {
		var me = this,
			vm = this.getViewModel(),
			roleStore = this.getViewModel().getStore('roleStore'),
			params = {
				loginName: vm.get('name'),
				password: vm.get('password')
			},
			url = 'login/authenticate.json';

		if (BC.loginMandant) {
			params.mandant = BC.loginMandant;
			params.businessCustomerNumber = params.loginName;
			url = 'login/authenticateCustomer.json';
		}

		BC.utils.RequestUtils
			.ajax({
				method: "POST",
				url: url,
				params: params,
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			/**
			 * @param result                        Ajax request response data.
			 * @param data.userLoginPosibilities    List of roles for current user.
			 */
			.then(function (result) {
				if (result.success && result.userLoginPosibilities) {

					result.userLoginPosibilities.forEach(function (item) {
						item.mandantRole = item.mandant.text + " - " + item.userRole.text;
					});

					roleStore.setData(result.userLoginPosibilities);
					if (result.userLoginPosibilities.length === 1) {
						me.getUserSessionInfo();
					} else {
						me.getViewModel().set('userId', result.userId);
						me.getViewModel().getStore('roleStore').setData(result.userLoginPosibilities);
						me.getView().getUserRoleDialog().show();
					}
					me.getView().getEl().hide()
				}
			})
			.done();
	},

	onRoleSelection: function () {
		var me = this;
		BC.utils.RequestUtils
			.ajax({
				method: "POST",
				url: 'login/login.json',
				params: {
					userId: this.getViewModel().get('userId'),
					mandant: this.getViewModel().get('userRoleSelection.mandant.id'),
					userRole: this.getViewModel().get('userRoleSelection.userRole.id'),
					forceLogout: true
				}
			})
			.then(function (result) {
				if (result.success) {
					me.getUserSessionInfo();
				}
			})
			.done();
	},

	getUserSessionInfo: function () {
		var me = this,
			dlg = me.getView().getConsentToPersonalDataProcessingDialog();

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
					if (data.isConsentToPersonalDataProcessingGiven) {
						window.location.reload();
					}
					else {
						dlg.lookupViewModel().set('mandantContext', result.mandantContext);
						dlg.show();
					}
				}
			})
			.done();
	}
});