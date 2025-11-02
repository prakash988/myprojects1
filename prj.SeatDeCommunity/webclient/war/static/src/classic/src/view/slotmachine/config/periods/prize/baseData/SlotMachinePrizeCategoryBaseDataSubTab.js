/**
 * Slot Machine Prize Category Base Data Sub Tab
 *
 * @author Divya Sharma
 * @since 24-10-2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.prize.baseData.SlotMachinePrizeCategoryBaseDataSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.sdscSlotMachinePrizeCategoryBaseDataSubTab',

	requires: [
		'BC.component.Button',
		'BC.component.form.CheckBox',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.NumberField',
		'BC.component.form.TextArea',
		'BC.component.form.TextField',
		'BC.i18n',
		'BC.i18n.Localizator',
		'BC.utils.BehaviorUtils',
		'Ext.form.FieldContainer',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'SDSC.i18n',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryBaseDataOTOModel',
		'SDSC.view.slotmachine.config.periods.prize.baseData.SlotMachinePrizeCategoryBaseDataSubTabController',
		'SDSC.view.slotmachine.config.periods.prize.baseData.SlotMachinePrizeCategoryBaseDataSubTabViewModel'
	],

	controller: 'sdscSlotMachinePrizeCategoryBaseDataSubTabController',
	viewModel: { type: 'sdscSlotMachinePrizeCategoryBaseDataSubTabViewModel' },

	title: SDSC.i18n.text.KEY111,

	scrollable: true,

	listeners: {
		render: 'onRefresh'
	},

	layout: {
		type: 'vbox'
	},
	referenceHolder: true,
	reference: 'prizeCategoryBaseDataSubTab',
	modeHolder: true,
	bind: {
		mode: '{prizeCategoryBaseDataMode}'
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
			bindToRecord: 'prizeCategoryBaseData',
			markEditableFields: true,
			padding: '0 10 10 10',
			defaults: {
				margin: '10 40 0 0',
				width: 620,
				labelWidth: 300
			},

			items: (function () {

				var fPrizeCategoryDetailBaseDataOTO = SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryBaseDataOTOModel.metadata;

				return [
					{
						xtype: 'bcTextField',
						fieldLabel: SDSC.i18n.text.KEY126,
						metadata: fPrizeCategoryDetailBaseDataOTO.prizeCategoryName,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
						width: 850
					},
					{
						xtype: 'bcTextArea',
						fieldLabel: SDSC.i18n.text.KEY137,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
						width: 850,
						height: 120,
						metadata: fPrizeCategoryDetailBaseDataOTO.prizeCategoryDescription
					},
					{
						xtype: 'bcKeyValueCombo',
						editable: false,
						forceSelection: true,
						fieldLabel: SDSC.i18n.text.KEY181,
						metadata: fPrizeCategoryDetailBaseDataOTO.slotMachineImage,
						addEmptyValue: true,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
						bind: {
							store: '{slotMachineImageStore}'
						},
						listeners: {
							change: 'onSlotMachineImageChange'
						}
					},
					{
						xtype: 'fieldcontainer',
						layout: 'hbox',
						hideEmptyLabel: false,
						items: [
							{
								xtype: 'bcCheckBox',
								boxLabel: SDSC.i18n.text.KEY134,
								metadata: fPrizeCategoryDetailBaseDataOTO.extraDraw,
								bind: {
									modeBehavior: '{extraDrawModificationPermissionLevel}'
								},
								flex: 1
							},
							{
								xtype: 'bcCheckBox',
								boxLabel: SDSC.i18n.text.KEY174,
								metadata: fPrizeCategoryDetailBaseDataOTO.firstWin,
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
								flex: 1
							}
						]
					},
					{
						xtype: 'bcNumberField',
						fieldLabel: SDSC.i18n.text.KEY210,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
						width: 350,
						fieldStyle: 'text-align:right;',
						metadata: fPrizeCategoryDetailBaseDataOTO.prizeTotalCount
					},
					{
						xtype: 'bcNumberField',
						fieldLabel: SDSC.i18n.text.MAXIMALE_ANZAHL_AN_GEWINNEN_FUR_GK_VERKAUFER,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
						width: 350,
						fieldStyle: 'text-align:right;',
						metadata: fPrizeCategoryDetailBaseDataOTO.businessSalesmanPrizeTotalCount,
						validator: function(value) {
							return value <= this.lookupViewModel().get('prizeCategoryBaseData.prizeTotalCount')
								? true
								: SDSC.i18n.text.MAXIMALE_ANZAHL_AN_GEWINNEN_FUR_GK_VERKAUFER_MUSS_KLEINER_ODER_GLEICH_ANZAHL_DER_PREISE_SEIN
						}
					},
					{
						xtype: 'bcNumberField',
						fieldLabel: SDSC.i18n.text.KEY198,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
						width: 350,
						fieldStyle: 'text-align:right;',
						metadata: fPrizeCategoryDetailBaseDataOTO.minimalNoWinningDraws
					},
					{
						xtype: 'bcNumberField',
						fieldLabel: SDSC.i18n.text.KEY156,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
						width: 350,
						fieldStyle: 'text-align:right;',
						metadata: fPrizeCategoryDetailBaseDataOTO.minimalCoinsForWin
					}
				];
			})()
		}
	]
});
