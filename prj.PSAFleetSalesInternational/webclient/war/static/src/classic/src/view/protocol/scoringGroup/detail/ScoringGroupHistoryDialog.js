/**
 * Scoring Group History Dialog
 *
 * @author ilja.meleskevic
 * @since 04/01/2024
 */
Ext.define('PSAFS.view.protocol.scoringGroup.detail.ScoringGroupHistoryDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.psafsScoringGroupHistoryDialog',

	requires: [
		'BC.component.Button',
		'BC.component.grid.GridPanel',
		'Ext.layout.container.Fit',
		'Ext.toolbar.Fill',
		'PSAFS.i18n'
	],

	title: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupHistoryDialog.TITLE,

	width: '100%',
	maxHeight: 600,
	minHeight: 250,
	modal: true,
	autoWidth: true,
	resizable: true,
	validateOnShow: true,

	layout: 'fit',

	bbar: [
		'->',
		BC.component.Button.createButtonClose({
			handler: 'onScoringGroupHistoryDialogClose'
		})
	],

	items: [
		{
			xtype: 'bcGridPanel',
			reference: 'scoringGroupHistoryDialog',
			sortable: false,
			sortableColumns: false,
			enableColumnMove: false,
			scrollable: true,
			height: '100%',
			border: true,
			bind: {
				store: '{scoringGroupHistoryGridStore}',
			},
			columns: [],
		}
	]
});