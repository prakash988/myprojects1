/**
 * @author adam.dressler
 * @since 27.09.2017
 */
Ext.define('PSAFS.Application', {
	extend: 'PSAFS.AbstractApplication',

	requires: [
		'BC.utils.RequestUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.view.confirmation.Confirmation',
		'PSAFS.view.login.LoginDialog',
		'PSAFS.view.main.Main',
		'PSAFS.view.main.dialogs.ConsentToPersonalDataProcessingDialog',
		'PSAFS.view.opv.util.OpvUtils'
	],

	// routes: {
	// 	'opvTest/:flow': 'onOpvTest'
	// },
	//
	// onOpvTest: function (flow) {
	// 	PSAFS.view.opv.util.OpvUtils.resolveOpvWorkFlowType(flow);
	// },

	/**
	 * @inheritDoc
	 */
	launchMain: function () {
		if (BC.confirmation && BC.confirmation.isConfirmation) {
			Ext.create('PSAFS.view.confirmation.Confirmation');
			return
		}

		if (BC.isExternalData) {
			BC.utils.RequestUtils
				.ajax({
					url: 'system/readExternalData.json',
					params: { userContext: BC.userContext },
					tContext: BC.userContext,
					context: {
						mandantContext: BC.userContext
					}
				})
				.then(function (result) {
					var data = {
						externalData: result.externalData
					};
					if (result.success && data) {
						PSAFS.view.opv.util.OpvUtils.resolveOpvWorkFlowType(data);
					}
				})
				.done();
			return
		}

		/**
		 * @type{PSAFS.session.UserSessionInfoOTO} userSessionInfo
		 */
		var userSessionInfo = BC.User;

		if (userSessionInfo.isConsentToPersonalDataProcessingGiven) {
			Ext.create('PSAFS.view.main.Main', { startTabs: BC.startTabs });
		}
		else {
			Ext.create('PSAFS.view.main.dialogs.ConsentToPersonalDataProcessingDialog', {
				viewModel: {
					data: {
						mandantContext: BC.User.mandantContext
					}
				}
			});
		}
	},

	launchLogin: function () {
		Ext.create('PSAFS.view.login.LoginDialog', {
			viewModel: {
				data: {
					mandantContext: (BC.loginMandant && PSAFS.EnumMetadata.system.Mandant.constants[BC.loginMandant])
						? PSAFS.EnumMetadata.system.Mandant.constants[BC.loginMandant].itemCode
						: null
				}
			}
		});
	}
});