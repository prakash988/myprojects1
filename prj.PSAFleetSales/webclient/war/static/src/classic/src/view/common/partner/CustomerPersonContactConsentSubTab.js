/**
 * CustomerPersonContactConsentSubTab
 *
 * @author Sreeraj Rajappan
 * @since 30-01-2018
 */
Ext.define('PSAFS.view.common.partner.CustomerPersonContactConsentSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsCustomerPersonContactConsentSubTab',

	requires: [
		'BC.component.form.CheckBox',
		'BC.utils.BehaviorUtils',
		'Ext.container.Container',
		'Ext.layout.container.VBox',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.ConsentToPersonalDataProcessingOTOModel',
		'PSAFS.modelGen.customer.CustomerPersonDetailOTOModel',
		'PSAFS.view.common.partner.CustomerPersonContactConsentSubTabController',
		'PSAFS.view.common.partner.CustomerPersonContactConsentSubTabViewModel'
	],

	viewModel: { type: 'psafsCustomerPersonContactConsentSubTabViewModel' },
	controller: 'psafsCustomerPersonContactConsentSubTabController',

	closable: false,
	modeHolder: true,

	bind: {
		mode: '{dialogMode}'
	},

	title: PSAFS.i18n.text.customer.title.CONTACTCONSENT,

	listeners: {
		render: 'onRefresh'
	},

	padding: 10,

    items: [
		{
			xtype: 'container',
			reference: 'consentCheckBoxContainer',
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			defaults: {
				xtype: 'bcCheckBox',
				labelWidth : 250,
				margin: '0 0 5 0',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
			},
			items: [
				{
					fieldLabel : PSAFS.i18n.text.customer.consent.field.label.BYPHONE,
					name: PSAFS.modelGen.customer.ConsentToPersonalDataProcessingOTOModel.metadata.isPhoneNotAllowed.name,
					metadata: [PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.consentToPersonalDataProcessing, PSAFS.modelGen.customer.ConsentToPersonalDataProcessingOTOModel.metadata.isPhoneNotAllowed],
					bind: {
						modeBehavior: '{stopModeBehavior}'
					}
				},
				{
					fieldLabel: PSAFS.i18n.text.customer.consent.field.label.BYHANDY,
					name: PSAFS.modelGen.customer.ConsentToPersonalDataProcessingOTOModel.metadata.isMobileNotAllowed.name,
					metadata: [PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.consentToPersonalDataProcessing, PSAFS.modelGen.customer.ConsentToPersonalDataProcessingOTOModel.metadata.isMobileNotAllowed],
					bind: {
						modeBehavior: '{stopModeBehavior}'
					}
				},
				{
					fieldLabel: PSAFS.i18n.text.customer.consent.field.label.BYEMAIL,
					name: PSAFS.modelGen.customer.ConsentToPersonalDataProcessingOTOModel.metadata.isEmailNotAllowed.name,
					metadata: [PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.consentToPersonalDataProcessing, PSAFS.modelGen.customer.ConsentToPersonalDataProcessingOTOModel.metadata.isEmailNotAllowed],
					bind: {
						modeBehavior: '{stopModeBehavior}'
					}
				},
				{
					fieldLabel: PSAFS.i18n.text.customer.consent.field.label.BYPOST,
					name: PSAFS.modelGen.customer.ConsentToPersonalDataProcessingOTOModel.metadata.isPostNotAllowed.name,
					metadata: [PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.consentToPersonalDataProcessing, PSAFS.modelGen.customer.ConsentToPersonalDataProcessingOTOModel.metadata.isPostNotAllowed],
					bind: {
						modeBehavior: '{stopModeBehavior}'
					}
				},
				{
					fieldLabel: PSAFS.i18n.text.customer.consent.field.label.UNDELIVERABLEADDRESS,
					name: PSAFS.modelGen.customer.ConsentToPersonalDataProcessingOTOModel.metadata.isUndeliverableAddress.name,
					metadata: [PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.consentToPersonalDataProcessing, PSAFS.modelGen.customer.ConsentToPersonalDataProcessingOTOModel.metadata.isUndeliverableAddress]
				},
				{
					fieldLabel: PSAFS.i18n.text.customer.consent.field.label.MARKETRESEARCH,
					name: PSAFS.modelGen.customer.ConsentToPersonalDataProcessingOTOModel.metadata.isMarketResearchNotAllowed.name,
					metadata: [PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.consentToPersonalDataProcessing, PSAFS.modelGen.customer.ConsentToPersonalDataProcessingOTOModel.metadata.isMarketResearchNotAllowed]
				},
				{
					fieldLabel: PSAFS.i18n.text.customer.consent.field.label.INCORRECTADDRESS,
					name: PSAFS.modelGen.customer.ConsentToPersonalDataProcessingOTOModel.metadata.isIncorrectAddress.name,
					metadata: [PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.consentToPersonalDataProcessing, PSAFS.modelGen.customer.ConsentToPersonalDataProcessingOTOModel.metadata.isIncorrectAddress]
				},
				{
					fieldLabel: PSAFS.i18n.text.customer.consent.field.label.INCORRECTADDRESS1,
					name: PSAFS.modelGen.customer.ConsentToPersonalDataProcessingOTOModel.metadata.isCustomerPersonDeceased.name,
					metadata: [PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.consentToPersonalDataProcessing, PSAFS.modelGen.customer.ConsentToPersonalDataProcessingOTOModel.metadata.isCustomerPersonDeceased]
				}
			]
		}
    ]
});