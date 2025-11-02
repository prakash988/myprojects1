/**
 * ConsentToPersonalDataProcessingDialog
 *
 * @author Sreeraj Rajappan
 * @since 31-05-2018
 */
Ext.define('PSAFS.view.main.dialogs.ConsentToPersonalDataProcessingDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsConsentToPersonalDataProcessingDialog',

	requires: [
		'BC.utils.BehaviorUtils',
		'Ext.layout.container.VBox',
		'Ext.panel.Panel',
		'Ext.toolbar.Fill',
		'PSAFS.AppUtils',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.view.main.dialogs.ConsentToPersonalDataProcessingDialogController',
		'PSAFS.view.main.dialogs.ConsentToPersonalDataProcessingDialogViewModel'
	],

	viewModel: { type: 'psafsConsentToPersonalDataProcessingDialogViewModel' },
	controller: 'psafsConsentToPersonalDataProcessingDialogController',

	title: PSAFS.i18n.text.common.consent.TITLE1,
	layout: {
		type: 'vbox',
		align: 'stretch'
	},
	cls: 'adjust-window-position-to-middle',

	closable: false,
	autoShow: true,
	width: 500,

	items: [
		{
			xtype: 'panel',
			items: [
				{
					xtype: 'box',
					padding: '25 10 20 10',
					html: PSAFS.i18n.keys.common.consent.TEXT.getText(PSAFS.AppUtils.mandantLocale(
						(BC.loginMandant && PSAFS.EnumMetadata.system.Mandant.constants[BC.loginMandant])
							? PSAFS.EnumMetadata.system.Mandant.constants[BC.loginMandant].itemCode
							: BC.User.mandantContext)
					)
				}
			]
		}
	],
	fbar: [
		PSAFS.component.Button.createButtonOk({
			handler: 'onAcceptConsent',
			text: PSAFS.i18n.text.common.consent.button.ACCEPT,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
		}),
		"->",
		PSAFS.component.Button.createButtonCancel({
			handler: 'onDeclineConsent',
			text: PSAFS.i18n.text.common.consent.button.DECLINE,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
		})
	]
});
