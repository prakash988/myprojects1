/**
 * Scoring Group Discounts SubTab view
 *
 * @author ilja.meleskevic
 * @since 17/08/2023
 */
Ext.define('PSAFS.view.protocol.scoringGroup.detail.discounts.ScoringGroupDiscountsSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsScoringGroupDiscountsSubTab',

	requires: [
		'BC.component.form.DateField',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.ClassicGridUtils',
		'Ext.form.FieldSet',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.scoring.ScoringGroupCarModelBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.scoring.ScoringGroupCarModelItemOTOModel',
		'PSAFS.view.protocol.scoringGroup.detail.discounts.ScoringGroupDiscountsSubTabController',
		'PSAFS.view.protocol.scoringGroup.detail.discounts.ScoringGroupDiscountsSubTabViewModel'
	],

	viewModel: { type: 'psafsScoringGroupDiscountsSubTabViewModel' },
	controller: 'psafsScoringGroupDiscountsSubTabController',

	layout: {
		type: 'fit'
	},
	modeHolder: true,
	bind: {
		mode: '{subTabMode}'
	},

	title: PSAFS.i18n.text.view.protocol.scoringGroup.detail.discounts.ScoringGroupDiscountsSubTab.TITLE,

	dockedItems: [
		{
			dock: 'top',
			items: [
				{
					xtype: 'bcDateField',
					fieldLabel: PSAFS.i18n.text.view.protocol.scoringGroup.detail.discounts.ScoringGroupDiscountsSubTab.fieldset.bcDateField.fieldLabel.SHOW_DISCOUNTS_VALID_AT,
					editable: true,
					showToday: true,
					margin: '10 10 10 10',
					reference: 'scoringGroupDiscountsSubTabDateField',
					labelWidth: 200,
					bind: {
						minValue: '{minimalReferenceDate}',
						maxValue: '{maximalReferenceDate}',
						value: '{referenceDate}',
					},
					listeners: {
						select: 'onReferenceDateSelect'
					}
				},
			]
		}
	],

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			reference: 'scoringGroupDiscountsSubTabGrid',
			gridConfig: 'later',
			bind: {
				store: '{gridStore}',
				gridConfig: '{gridConfig}'
			},
			listeners: {
				beforegridreconfigure: 'beforeScoringGroupSubTabGridReconfigure'
			},

			exportConfig: {
				permissionFieldName: PSAFS.modelGen.protocol.scoring.ScoringGroupCarModelBrowseViewOTOModel.metadata.scoringGroupCarModelListExportPermissionLevel.name,
			},
			columns: function () {
				const metaData = PSAFS.modelGen.protocol.scoring.ScoringGroupCarModelItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;
				return [
					getCol({
						text: PSAFS.i18n.text.view.protocol.scoringGroup.detail.discounts.ScoringGroupDiscountsSubTab.fieldset.bcBrowseGridPanel.column.MODEL_ID,
						tooltip: PSAFS.i18n.text.view.protocol.scoringGroup.detail.discounts.ScoringGroupDiscountsSubTab.fieldset.bcBrowseGridPanel.column.tooltip.MODEL_ID,
						metadata: metaData.carModelCode,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.scoringGroup.detail.discounts.ScoringGroupDiscountsSubTab.fieldset.bcBrowseGridPanel.column.MODEL_DESCRIPTION,
						tooltip: PSAFS.i18n.text.view.protocol.scoringGroup.detail.discounts.ScoringGroupDiscountsSubTab.fieldset.bcBrowseGridPanel.column.tooltip.MODEL_DESCRIPTION,
						metadata: metaData.carModelName,
						cellTooltip: true
					})
				]
			}
		}
		// 	],
		// },
	]
});