/**
 * Slot Machine Period Base Data SubTab
 *
 * @author Divya Sharma
 * @since 25-09-2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.baseData.SlotMachinePeriodBaseDataSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.sdscConfigPeriodsDetailBaseDataSubTab',

	requires: [
		'BC.component.Button',
		'BC.component.form.DateField',
		'BC.component.form.FormPanel',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'Ext.layout.container.VBox',
		'SDSC.component.form.TextArea',
		'SDSC.i18n',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodBaseDataOTOModel',
		'SDSC.view.slotmachine.config.periods.baseData.SlotMachinePeriodBaseDataSubTabController',
		'SDSC.view.slotmachine.config.periods.baseData.SlotMachinePeriodBaseDataSubTabViewModel'
	],

	controller: 'sdscSlotMachinePeriodBaseDataSubTabController',
	viewModel: { type: 'sdscSlotMachinePeriodBaseDataSubTabViewModel' },

	title: SDSC.i18n.text.KEY111,
	scrollable: true,

	listeners: {
		render: 'onRefresh'
	},

	layout: {
		type: 'vbox'
	},
	referenceHolder: true,
	reference: 'baseDataSubTab',
	modeHolder: true,
	bind: {
		mode: '{periodBaseDataMode}'
	},

	tbar: [
		BC.component.Button.createButtonEdit({
			handler: 'onEdit',
			margin: '5 5 5 10',
			bind: {
				modeBehavior: '{baseDataModificationButtonModeBehavior}'
			}
		}),
		BC.component.Button.createButtonSave({
			handler: 'onSave',
			formBind: true,
			margin: '5 5 5 10',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		}),
		BC.component.Button.createButtonCancel({
			handler: 'onCancel',
			margin: '5 5 5 10',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		})
	],

	items: [
		{
			xtype: 'bcFormPanel',
			bindToRecord: 'periodBaseData',
			markEditableFields: true,
			padding: '0 10 10 10',
			defaults: {
				margin: '10 40 0 0',
				width: 850,
				labelWidth: 130
			},
			items: (function () {

				var fPeriodDetailBaseDataOTO = SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodBaseDataOTOModel.metadata;

				return [
					{
						xtype: 'bcTextField',
						fieldLabel: SDSC.i18n.text.KEY199,
						metadata: fPeriodDetailBaseDataOTO.periodName,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
					},
					{
						xtype: 'bcTextField',
						fieldLabel: SDSC.i18n.text.KEY126,
						metadata: fPeriodDetailBaseDataOTO.title,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
					},
					{
						xtype: 'bcDateField',
						fieldLabel: SDSC.i18n.text.KEY110,
						width: 300,
						listeners: {
							select: 'onValidSinceDateSelect'
						},
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
						metadata: fPeriodDetailBaseDataOTO.validSince,
						editable: false
					},
					{
						xtype: 'bcDateField',
						fieldLabel: SDSC.i18n.text.KEY124,
						bind: {
							minValue: '{validSince}'
						},
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
						width: 300,
						metadata: fPeriodDetailBaseDataOTO.validUntil,
						editable: false
					},
					{
						xtype: 'bcTextField',
						fieldLabel: SDSC.i18n.text.KEY115,
						metadata: fPeriodDetailBaseDataOTO.topLine,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
					},
					{
						xtype: 'bcLocalizedEnumCombo',
						enumName: SDSC.EnumMetadata.competition.SlotMachineMode.systemName,
						fieldLabel: SDSC.i18n.text.KEY164,
						metadata: fPeriodDetailBaseDataOTO.slotMachineMode,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
						width: 300,
						editable: false,
						forceSelection: true
					},
					{
						xtype: 'bcLocalizedEnumCombo',
						enumName: SDSC.EnumMetadata.competition.SlotMachineTheme.systemName,
						fieldLabel: SDSC.i18n.text.KEY11,
						metadata: fPeriodDetailBaseDataOTO.slotMachineTheme,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
						width: 300,
						editable: false,
						forceSelection: true
					},
					{
						xtype: 'sdscTextArea',
						fieldLabel: SDSC.i18n.text.KEY135,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
						height: 150,
						metadata: fPeriodDetailBaseDataOTO.description
					}
				];
			})()
		}
	]
});
