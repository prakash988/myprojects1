/**
 * ProtocolType Dialog
 *
 * @author ilja.meleskevic
 * @since 28/08/2023
 */
Ext.define('PSAFS.view.protocol.scoringGroup.detail.baseData.protocolTypeDialog.ProtocolTypeDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.psafsProtocolTypeDialog',

	requires: [
		'BC.component.grid.GridPanel',
		'BC.utils.ClassicGridUtils',
		'Ext.grid.column.Check',
		'PSAFS.component.Button',
		'PSAFS.modelGen.protocol.scoring.AvailableProtocolTypeItemOTOModel',
		'PSAFS.view.protocol.scoringGroup.detail.baseData.protocolTypeDialog.ProtocolTypeDialogController',
		'PSAFS.view.protocol.scoringGroup.detail.baseData.protocolTypeDialog.ProtocolTypeDialogViewModel'
	],

	viewModel: { type: 'psafsProtocolTypeDialogViewModel' },
	controller: /*  */ 'psafsProtocolTypeDialogController',
	title: PSAFS.i18n.text.view.protocol.scoringGroup.detail.scoringGroup.protocolTypeDialog.protocolTypeDialog.TITLE,
	listeners: {
		render: 'onRender'
	},
	buttons: [
		PSAFS.component.Button.createButtonCancel({
			handler: 'onCancel'
		}),
		PSAFS.component.Button.createButtonNext({
			bind: {
				behavior: '{buttonNextBehavior}',
			},
			handler: 'onNext',
		})
	],
	items: [
		{
			xtype: 'bcGridPanel',
			reference: 'scoringGroupProtocolTypeGrid',

			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}'
			},

			width: 1200,
			height: 400,
			border: true,
			bodyBorder: true,
			selModel: {
				mode: 'MULTI' // Allows selection of multiple rows
			},
			checkboxSelect: true,

			columns: function () {
				const getCol = BC.utils.ClassicGridUtils.getColumnByType,
					metaData = PSAFS.modelGen.protocol.scoring.AvailableProtocolTypeItemOTOModel.metadata;

				return [
					{
						xtype: 'checkcolumn',
						text: PSAFS.i18n.text.view.protocol.scoringGroup.detail.scoringGroup.protocolTypeDialog.protocolTypeDialog.column.text.SELECTED,
						dataIndex: 'selected',
						sortable: true,
						listeners: {
							checkchange: 'onCheckChange'
						}
					},
					getCol({
						text: PSAFS.i18n.text.view.protocol.scoringGroup.detail.scoringGroup.protocolTypeDialog.protocolTypeDialog.column.text.PROTOCOL_TYPE,
						metadata: metaData.protocolTypeName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.scoringGroup.detail.scoringGroup.protocolTypeDialog.protocolTypeDialog.column.text.BASE_CONDITION,
						metadata: metaData.protocolBaseConditionName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.scoringGroup.detail.scoringGroup.protocolTypeDialog.protocolTypeDialog.column.text.MODEL_SET,
						metadata: metaData.carModelSetName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.scoringGroup.detail.scoringGroup.protocolTypeDialog.protocolTypeDialog.column.text.PROMO_CODES,
						metadata: metaData.promoCodes,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.scoringGroup.detail.scoringGroup.protocolTypeDialog.protocolTypeDialog.column.text.VALID_SINCE,
						metadata: metaData.validSince,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.scoringGroup.detail.scoringGroup.protocolTypeDialog.protocolTypeDialog.column.text.VALID_UNTIL,
						metadata: metaData.validUntil,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.scoringGroup.detail.scoringGroup.protocolTypeDialog.protocolTypeDialog.column.text.STATUS,
						metadata: metaData.protocolBaseConditionState,
						cellTooltip: true
					}),
				]
			}
		},
	]

});