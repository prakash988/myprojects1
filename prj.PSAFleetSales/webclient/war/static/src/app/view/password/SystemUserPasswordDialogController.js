/**
 * TODO - add description
 *
 * @author adam.dressler
 * @since 24.11.2017
 */
Ext.define('PSAFS.view.password.SystemUserPasswordDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsSystemUserPasswordDialogController',

	onCancelButtonClick: function () {
		var view = this.getView();
		view.getForm().reset(true);
		view.hide();
	},

	onSaveButtonClick: function () {
		var me = this;

		BC.utils.RequestUtils
			.ajax({
				url: 'system/updatePassword.json',
				params: this.getView().getForm().getValues()
			})
			.then(function (result) {
				if (result.success) {
					me.logoutFromApplication();
				}
			})
			.done();
	},

	logoutFromApplication: function () {
		this.getView().setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'login/logout.json',
				method: 'GET'
			})
			.then(function (result) {
				if (result.success) {
					location.reload();
				}
			})
			.done();
	}

});