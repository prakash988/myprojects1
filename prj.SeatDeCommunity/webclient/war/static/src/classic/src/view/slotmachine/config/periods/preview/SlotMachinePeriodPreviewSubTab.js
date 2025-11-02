/**
 * Slot machine period preview sub tab
 *
 * @author simon.kohout
 * @since 13.09.2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.preview.SlotMachinePeriodPreviewSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.sdscSlotMachinePeriodPreviewSubTab',

	requires: [
		'BC.component.form.DateField',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'SDSC.i18n',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePreviewDataOTOModel',
		'SDSC.view.slotmachine.config.periods.preview.SlotMachinePeriodPreviewSubTabController',
		'SDSC.view.slotmachine.config.periods.preview.SlotMachinePeriodPreviewSubTabViewModel'
	],

	uses: [
		'SDSC.view.slotmachine.SlotMachine'
	],

	controller: 'sdscSlotMachinePeriodPreviewSubTabController',
	viewModel: { type: 'sdscSlotMachinePeriodPreviewSubTabViewModel' },

	title: SDSC.i18n.text.KEY119,


	listeners: {
		render: 'onRefresh'
	},


	layout: {
		type: 'vbox',
		align: 'stretch'
	},
	tbar: [{
		xtype: 'container',
		layout: {
			type: 'hbox',
			align: 'stretch'
		},
		flex: 1,
		items: [
			{
				xtype: 'tbfill'
			}, {
				xtype: 'bcFormPanel',
				bindToRecord: 'slotMachinePreviewData',
				hidden: true,
				layout: {
					type: 'hbox',
					align: 'stretch'
				},
				bind: {
					behavior: '{slotMachinePreviewFormBehavior}'
				},
				items: [
					{
						xtype: 'bcDateField',
						width: 350,
						fieldLabel: SDSC.i18n.text.KEY202,
						metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachinePreviewDataOTOModel.metadata.previewDate,
						editable: false
					},
					{
						xtype: 'bcKeyValueCombo',
						width: 350,
						margin: '0 50 0 15',
						fieldLabel: SDSC.i18n.text.KEY184,
						metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachinePreviewDataOTOModel.metadata.slotMachineImage,
						editable: false,
						bind: {
							store: '{slotMachineImageStore}'
						}
					}, {
						xtype: 'button',
						formBind: true,
						margin: '0 15 0 15',
						text: SDSC.i18n.text.KEY153,
						handler: 'onGeneratePreviewDraw'
					}, {
						xtype: 'button',
						text: SDSC.i18n.text.KEY159,
						handler: 'onResetPreviewDraw'
					}]
			}, {
				xtype: 'tbfill'
			}]

	}],

	getSlotMachineConfig: function () {
		return {
			xtype: 'sdscSlotMachine'
		}
	}
});
