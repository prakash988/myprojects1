/**
 * @author adam.dressler
 * @since 27.09.2017
 */
Ext.define('PSAFS.Application', {
	extend: 'PSAFS.AbstractApplication',

	requires: [
		'BC.utils.RequestUtils',
		'EXT.i18n',             //PDA: it has to be here
		'EXT.i18n.Localizator', //PDA: it has to be here
		'PSAFS.EnumMetadata',
		'PSAFS.view.confirmation.Confirmation',
		'PSAFS.view.extsys.util.C1stUtils',
		'PSAFS.view.login.LoginDialog',
		'PSAFS.view.main.Main'
	],

	uses: [
		'PSAFS.exception.CustomMessages'
	],


	/**
	 * @inheritDoc
	 */
	launchMain: function () {
		PSAFS.exception.CustomMessages.registerCustomMessage();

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
					const data = result.data;
					if (result.success && data) {
						PSAFS.view.extsys.util.C1stUtils.resolveC1stWorkFlowType(data);
					}
				})
				.done();
			return
		}

		Ext.create('PSAFS.view.main.Main');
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