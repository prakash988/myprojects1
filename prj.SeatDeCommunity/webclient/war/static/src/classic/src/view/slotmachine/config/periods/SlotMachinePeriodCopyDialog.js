/**
 * Slot machine period copy dialog
 *
 * @author simon.kohout
 * @since 06.11.2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.SlotMachinePeriodCopyDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.sdscSlotMachinePeriodCopyDialog',

	requires: [
		'BC.component.Button',
		'BC.component.form.DateField',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.TextField',
		'SDSC.i18n',
		'SDSC.modelGen.lottery.slotmachine.config.CopiedSlotMachinePeriodITOModel',
		'SDSC.view.slotmachine.config.periods.SlotMachinePeriodCopyDialogController',
		'SDSC.view.slotmachine.config.periods.SlotMachinePeriodCopyDialogViewModel'
	],

	modal: true,
	closable: true,
	closeAction: 'destroy',

	controller: 'sdscSlotMachinePeriodCopyDialogController',
	viewModel: { type: 'sdscSlotMachinePeriodCopyDialogViewModel' },

	title: SDSC.i18n.text.KEY182,


	/**
	 * @event afterperiodcopy fires after creating new period
	 */

	/**
	 * @param {string | null} competitionId
	 */
	open: function (competitionId) {
		this.getController().onOpen(competitionId);
	},

	form: {
		bindToRecord: 'copiedSlotMachinePeriod',
		buttons: [
			BC.component.Button.createButtonOk({
				formBind: true,
				handler: 'onCopyPeriod'
			}),
			BC.component.Button.createButtonClose({
				handler: 'onClose'
			})],
		defaults: {
			labelWidth: 150,
			width: 350
		},
		items: function () {
			var mCopiedSlotMachinePeriodITOModel = SDSC.modelGen.lottery.slotmachine.config.CopiedSlotMachinePeriodITOModel.metadata;

			return [
				{
					xtype: 'bcKeyValueCombo',
					fieldLabel: SDSC.i18n.text.KEY169,
					name: 'selectedCompetitionId',
					editable: false,
					bind: {
						store: '{competitionStore}'
					},
					value: null,
					allowBlank: false,
					listeners: {
						change: 'onCompetitionSelect'
					}
				},
				{
					xtype: 'bcKeyValueCombo',
					fieldLabel: SDSC.i18n.text.KEY208,
					disabled: true,
					metadata: mCopiedSlotMachinePeriodITOModel.slotMachinePeriodId,
					editable: false,
					bind: {
						store: '{slotMachinePeriodStore}',
						disabled: '{periodComboDisabled}'
					}
				},
				{
					xtype: 'bcTextField',
					fieldLabel: SDSC.i18n.text.KEY199,
					metadata: mCopiedSlotMachinePeriodITOModel.periodName
				},
				{
					xtype: 'bcDateField',
					fieldLabel: SDSC.i18n.text.KEY110,
					metadata: mCopiedSlotMachinePeriodITOModel.validSince,
					editable: false,
					bind: {
						maxValue: '{copiedSlotMachinePeriod.' + mCopiedSlotMachinePeriodITOModel.validUntil.name + '}'
					}
				},
				{
					xtype: 'bcDateField',
					fieldLabel: SDSC.i18n.text.KEY124,
					metadata: mCopiedSlotMachinePeriodITOModel.validUntil,
					editable: false,
					bind: {
						minValue: '{copiedSlotMachinePeriod.' + mCopiedSlotMachinePeriodITOModel.validSince.name + '}'
					}
				}
			]

		}()
	}
})
;
