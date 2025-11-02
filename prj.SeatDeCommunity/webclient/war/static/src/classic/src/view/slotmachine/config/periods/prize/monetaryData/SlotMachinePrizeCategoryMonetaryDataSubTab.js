/**
 *
 * @author adam.dressler
 * @since 29.05.2019
 */
Ext.define('SDSC.view.slotmachine.config.periods.prize.monetaryData.SlotMachinePrizeCategoryMonetaryDataSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.sdscSlotMachinePrizeCategoryMonetaryDataSubTab',

	requires: [
		'BC.ToMetadata',
		'BC.component.Button',
		'BC.component.form.CheckBox',
		'BC.component.form.DateField',
		'BC.component.form.FormPanel',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.NumberField',
		'BC.i18n',
		'BC.i18n.Localizator',
		'BC.utils.BehaviorUtils',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'SDSC.i18n',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryMonetaryDataOTOModel',
		'SDSC.view.slotmachine.config.periods.prize.monetaryData.SlotMachinePrizeCategoryMonetaryDataSubTabController',
		'SDSC.view.slotmachine.config.periods.prize.monetaryData.SlotMachinePrizeCategoryMonetaryDataSubTabViewModel'
	],

	viewModel: { type: 'sdscSlotMachinePrizeCategoryMonetaryDataSubTabViewModel' },
	controller: 'sdscSlotMachinePrizeCategoryMonetaryDataSubTabController',

	title: SDSC.i18n.text.KEY222,

	scrollable: true,

	listeners: {
		render: 'onRefresh'
	},

	layout: {
		type: 'vbox'
	},

	modeHolder: true,
	bind: {
		mode: '{prizeCategoryMonetaryDataMode}'
	},
	tbar: [
		BC.component.Button.createButtonEdit({
			handler: 'onEdit',
			margin: '5 5 5 0',
			bind: {
				modeBehavior: '{baseDataModificationButtonModeBehavior}'
			}
		}),
		BC.component.Button.createButtonSave({
			handler: 'onSave',
			formBind: true,
			margin: '5 5 5 0',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		}),
		BC.component.Button.createButtonCancel({
			handler: 'onCancel',
			margin: '5 5 5 0',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		})
	],

	items: [
		{
			xtype: 'bcFormPanel',
			markEditableFields: true,
			bindToRecord: 'prizeCategoryMonetaryData',
			items: [
				{
					xtype: 'container',
					layout: 'hbox',
					items: [
						{
							xtype: 'bcNumberField',
							labelWidth: 200,
							fieldLabel: SDSC.i18n.text.WERT__FUR_GEWINNVERSTEUERUNG_,
							allowBlank: false,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
							metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryMonetaryDataOTOModel.metadata.price,
							bind: {
								modeBehavior: '{priceModeBehavior}'
							}
						},
						{
							padding: '8 0 0 5',
							height: 20,
							html: '€'
						}
					]
				},
				{
					xtype: 'bcCheckBox',
					isFormField: false,
					labelWidth: 200,
					margin: '10 0 10 0',
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
					fieldLabel: SDSC.i18n.text.MEHRTEILIGER_GEWINN,
					bind: {
						value: '{multipartProfit}',
						modeBehavior: '{otherSettingsModeBehavior}'
					}
				},
				{
					xtype: 'bcNumberField',
					labelWidth: 200,
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
					fieldLabel: SDSC.i18n.text.ANZAHL_GEWINNTEILE_BEI_GEWINN,
					metadata: Ext.apply(
						SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryMonetaryDataOTOModel.metadata.prizeCount,
						{ minValue: 2 }
					),
					minValue: 2,
					allowBlank: false,
					bind: {
						modeBehavior: '{prizeCountModeBehavior}'
					}
				},
				{
					xtype: 'bcCheckBox',
					labelWidth: 200,
					fieldLabel: SDSC.i18n.text.TEILANNAHMEN_ERMOGLICHEN,
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
					metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryMonetaryDataOTOModel.metadata.prizeSplitPossible,
					bind: {
						modeBehavior: '{prizeCountModeBehavior}'
					}
				},
				{
					xtype: 'container',
					layout: 'hbox',
					items: [
						{
							xtype: 'bcLocalizedEnumCombo',
							labelWidth: 200,
							width: 520,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
							tooltipType: 'title',
							fieldLabel: SDSC.i18n.text.ABLEHNUNGSFRIST,
							allowBlank: false,
							queryMode: 'local',
							margin: '0 10 10 0',
							metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryMonetaryDataOTOModel.metadata.prizeRefusalDeadlineType,
							tooltipField: BC.ToMetadata.LocalizedEnumOTO.fields.text.name,
							bind: {
								store: '{prizeRefusalDeadlineTypeStore}',
								modeBehavior: '{otherSettingsModeBehavior}'
							}
						},
						{
							xtype: 'bcNumberField',
							metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryMonetaryDataOTOModel.metadata.refusalDecisionPeriod,
							allowBlank: false,
							bind: {
								modeBehavior: '{refusalDecisionPeriodModeBehavior}'
							}
						},
						{
							xtype: 'bcDateField',
							metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryMonetaryDataOTOModel.metadata.prizeRefusalDeadline,
							allowBlank: false,
							bind: {
								modeBehavior: '{prizeRefusalDeadlineModeBehavior}'
							}
						}
					]
				},
				{
					xtype: 'bcDateField',
					labelWidth: 200,
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
					fieldLabel: SDSC.i18n.text.DATUM_GEWINNZUWEISUNG,
					allowBlank: false,
					metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryMonetaryDataOTOModel.metadata.prizeAvailableAt,
					bind: {
						modeBehavior: '{otherSettingsModeBehavior}'
					}
				}
			]
		}
	]
});
