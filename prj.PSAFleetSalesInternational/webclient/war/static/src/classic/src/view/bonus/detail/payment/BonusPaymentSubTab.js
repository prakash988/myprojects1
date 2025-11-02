/**
 * Bonus Detail Payment Sub Tab
 *
 * @author jakub.moravec
 * @since 04-08-2021
 */
Ext.define('PSAFS.view.bonus.detail.payment.BonusPaymentSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsBonusPaymentSubTab',

	mixins: ['BC.component.tab.mixin.SubTabMixin'],

	requires: [
		'BC.component.form.ComboBox',
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.grid.FilterLocalizedEnumCombo',
		'BC.utils.BehaviorUtils',
		'EXT.i18n',
		'EXT.i18n.Localizator',
		'Ext.container.Container',
		'Ext.form.FieldSet',
		'Ext.layout.container.VBox',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.bonus.common.BonusCustomerRecipientKeyValueOTOModel',
		'PSAFS.modelGen.bonus.payment.BonusPaymentDataOTOModel',
		'PSAFS.view.bonus.detail.payment.BonusPaymentSubTabController',
		'PSAFS.view.bonus.detail.payment.BonusPaymentSubTabViewModel'
	],

	controller: /* */  'psafsBonusPaymentSubTabController',
	viewModel: { type: 'psafsBonusPaymentSubTabViewModel' },

	title: PSAFS.i18n.text.view.bonus.detail.payment.BonusPaymentSubTab.TITLE,

	modeHolder: true,
	bind: {
		mode: '{subTabMode}'
	},
	scrollable: true,

	tbar: [
		PSAFS.component.Button.createButtonEdit({
			handler: 'onEdit',
			bind: {
				permissionLevel: '{bonusPaymentSubTabData.bonusPaymentModificationPermissionLevel}'
			}
		}),
		PSAFS.component.Button.createButtonSave({
			handler: 'onSave',
			formBind: true,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		}),
		PSAFS.component.Button.createButtonCancel({
			handler: 'onEditCancel',
			hidden: true,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		})
	],

	/**
	 * @event datachanged
	 * @param {BC.view.panel.SlaveTab} subTab
	 */

	markEditableFields: true,

	layout: {
		type: 'vbox'
	},

	fieldDefaults: {
		labelWidth: 160
	},

	items: [
		{
			xtype: 'bcFormPanel',
			bindToRecord: 'bonusPaymentSubTabData',
			markEditableFields: true,
			maxWidth: 1300,
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			items: [
				{
					xtype: 'fieldset',
					title: PSAFS.i18n.text.view.bonus.detail.payment.BonusPaymentSubTab.fieldSet.BONUSPAYMENTS,
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					padding: 15,
					items: [
						{
							xtype: 'container',
							layout: {
								type: 'vbox'
							},
							flex: 1,
							defaults: {
								labelWidth: 150
							},
							items: [
								{
									xtype: 'bcFilterLocalizedEnumCombo',
									enumName: PSAFS.EnumMetadata.bonus.BonusPaymentScheduleType.systemName,
									fieldLabel: PSAFS.i18n.text.view.bonus.detail.payment.BonusPaymentSubTab.PAYMENTSCHEDULETYPE,
									metadata: PSAFS.modelGen.bonus.payment.BonusPaymentDataOTOModel.metadata.paymentScheduleType,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
									addEmptyValue: true
								},
								{
									xtype: 'bcFilterLocalizedEnumCombo',
									enumName: PSAFS.EnumMetadata.bonus.BonusPaymentRecipientType.systemName,
									fieldLabel: PSAFS.i18n.text.view.bonus.detail.payment.BonusPaymentSubTab.CUSTOMERPAYMENTRECIPIENT,
									metadata: PSAFS.modelGen.bonus.payment.BonusPaymentDataOTOModel.metadata.paymentRecipientType,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll,
									allowBlank: false
								},
								{
									xtype: 'bcComboBox',
									fieldLabel: PSAFS.i18n.text.view.bonus.detail.payment.BonusPaymentSubTab.CUSTOMERPAYMENTRECIPIENT1,
									metadata: PSAFS.modelGen.bonus.payment.BonusPaymentDataOTOModel.metadata.customerPaymentRecipient,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll,
									defaultBindProperty: 'selection',
									editable: true,
									forceSelection: true,
									hideTrigger: true,
									minChars: 3,
									width: 400,
									queryParam: 'query',
									bind: {
										store: '{clientComboStore}'
									}
								},
								{
									xtype: 'bcDisplayField',
									margin: '0 0 0 155',
									metadata: [
										PSAFS.modelGen.bonus.payment.BonusPaymentDataOTOModel.metadata.customerPaymentRecipient,
										PSAFS.modelGen.bonus.common.BonusCustomerRecipientKeyValueOTOModel.metadata.streetAndNumber
									]
								},
								{
									xtype: 'bcDisplayField',
									margin: '0 0 0 155',
									metadata: [
										PSAFS.modelGen.bonus.payment.BonusPaymentDataOTOModel.metadata.customerPaymentRecipient,
										PSAFS.modelGen.bonus.common.BonusCustomerRecipientKeyValueOTOModel.metadata.zipAndCity
									]
								}
							]
						}
					]
				}
			]
		}
	]
})
;