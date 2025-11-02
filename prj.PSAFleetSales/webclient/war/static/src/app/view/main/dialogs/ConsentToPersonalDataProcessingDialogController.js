/**
 * ConsentToPersonalDataProcessingDialogController
 *
 * @author Sreeraj Rajappan
 * @since 31-05-2018
 */
Ext.define('PSAFS.view.main.dialogs.ConsentToPersonalDataProcessingDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsConsentToPersonalDataProcessingDialogController',

	requires: [
		'BC.i18n',
		'PSAFS.i18n'
	],

	onAcceptConsent: function () {
		var me = this,
			vm = me.getViewModel();

		BC.utils.RequestUtils
			.ajax({
				url: 'system/giveConsentToPersonalDataProcessing.json',
				params: {
					userContext: vm.get('mandantContext')
				},
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				if (result.success) {
					location.reload();
				}
			})
			.done();
	},

	onDeclineConsent: function () {
		var me = this,
			vm = me.getViewModel();

		Ext.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, PSAFS.i18n.text.common.consent.text.WITHDRAW, function (button) {

			if (button === 'yes') {
				BC.utils.RequestUtils
					.ajax({
						url: 'system/withdrawConsentToPersonalDataProcessing.json',
						params: {
							userContext: vm.get('mandantContext')
						},
						context: {
							mandantContext: vm.get('mandantContext')
						}
					})
					.then(function (result) {
						if (result.success) {
							me.logoutFromApplication();
						}
					})
					.done();
			}
		}, this);
	},

	logoutFromApplication: function () {
		var me = this,
			v = me.getView();

		v.setLoading(true);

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