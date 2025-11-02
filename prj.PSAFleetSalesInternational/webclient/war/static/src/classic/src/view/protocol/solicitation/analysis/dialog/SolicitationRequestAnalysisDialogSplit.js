/**
 * Solicitation Request Analysis Dialog - set Base Condition Validity
 *
 * @author ilja.meleskevic
 * @since 30/11/2023
 */
Ext.define('PSAFS.view.protocol.solicitation.analysis.dialog.SolicitationRequestAnalysisDialogSplit', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsSolicitationRequestAnalysisDialogSplit',

	requires: [
		'BC.component.form.DateField',
		'BC.component.form.DisplayField',
		'BC.utils.DateUtils',
		'Ext.layout.container.VBox',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.solicitation.analysis.ScoringGroupChangeRequestExecutionDataOTOModel'
	],

	modal: true,

	title: PSAFS.i18n.text.view.protocol.solicitation.analysis.dialog.SolicitationRequestAnalysisDialogSplit.TITLE,

	listeners: {
	 render: function(){
		 BC.utils.DateUtils.createDateFieldValidationDependency(this.down('[name=validSince]'), this.down('[name=validUntil]'), true);
	 }
	},

	layout: 'vbox',

	form: {
		margin: 0,
		padding: 0,
		bindToRecord: 'scoringGroupChangeRequestExecutionData',
		buttons: [
			PSAFS.component.Button.createButtonOk({
				formBind: true,
				handler: function (button) {
					const dialog = button.up('bcFormDialogWindow');
					dialog.fireEvent('executeChangeRequest');
					dialog.destroy();
				},
			}),

			PSAFS.component.Button.createButtonClose({
				handler: function () {
					this.up('bcFormDialogWindow').destroy();
				}
			})
		],

		fieldDefaults: {
			width: 400,
			labelWidth: 200,
			padding: '0 10 0 0',
			grow: true
		},
		items: [
			{
				xtype: 'bcDisplayField',
				value: PSAFS.i18n.text.view.protocol.solicitation.analysis.dialog.SolicitationRequestAnalysisDialogSplit.displayField.TEXT,
				width: 500,
				isTextNoWrap: false
			},
			{
				xtype: 'bcDateField',
				fieldLabel: PSAFS.i18n.text.view.protocol.solicitation.analysis.dialog.SolicitationRequestAnalysisDialogSplit.dateField.validSince.LABEL,
				metadata: PSAFS.modelGen.protocol.solicitation.analysis.ScoringGroupChangeRequestExecutionDataOTOModel.metadata.validSince,
				editable: true,
				reference: 'validSinceDateField',
				bindOn: 'both',
				bind: {
					minValue: '{scoringGroupChangeRequestExecutionData.minimalValidSince}',
					maxValue: '{scoringGroupChangeRequestExecutionData.maximalValidSince}',
				}
			},
			{
				xtype: 'bcDateField',
				fieldLabel: PSAFS.i18n.text.view.protocol.solicitation.analysis.dialog.SolicitationRequestAnalysisDialogSplit.dateField.validUntil.LABEL,
				metadata: PSAFS.modelGen.protocol.solicitation.analysis.ScoringGroupChangeRequestExecutionDataOTOModel.metadata.validUntil,
				editable: true,
				reference: 'validUntilDateField',
				bindOn: 'both',
				bind: {
					minValue: '{scoringGroupChangeRequestExecutionData.minimalValidUntil}',
					maxValue: '{scoringGroupChangeRequestExecutionData.maximalValidUntil}',
				}
			}
		]
	}
});