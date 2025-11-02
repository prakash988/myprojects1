/**
 * External System Data Export Statistics Container
 *
 * @author bretislav.kindl
 * @since 01.07.2022
 */
Ext.define('PSAFS.component.externalSystem.ExternalSystemDataExportStatisticsContainer', {
	extend: 'Ext.form.FieldContainer',
	alias: 'widget.psafsExternalSystemDataExportStatisticsContainer',

	requires: [
		'BC.component.Button',
		'BC.component.form.DisplayField',
		'BC.utils.DateUtils',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'PSAFS.IconClassMap',
		'PSAFS.i18n',
		'PSAFS.modelGen.extsys.ExternalSystemDataExportStatisticsItemOTOModel',
		'PSAFS.modelGen.extsys.ExternalSystemDataExportStatisticsOTOModel'
	],

	config: {
		/**
		 * @cfg {PSAFS.extsys.ExternalSystemDataExportStatisticsOTO}
		 */
		externalSystemDataExportStatistics: null,
		/**
		 * @cfg {Object} displayField Configuration for the display field
		 */
		displayField: {
			xtype: 'bcDisplayField',
			defaultBindProperty: null,
			padding: '0 0 0 5',
			fieldStyle: 'display: block; margin-left: auto; margin-right: auto; margin-top: 3px; width: 50%;',
			minHeight: 16,
			width: 30,
			iconOnly: true,
			iconMapper: PSAFS.IconClassMap
		},
	},

	/**
	 * @event exportdata
	 */

	layout: {
		type: 'hbox',
		align: 'stretch'
	},

	hidden: true,

	items: [
		BC.component.Button.createButtonExport({
			text: '',
			action: PSAFS.modelGen.extsys.ExternalSystemDataExportStatisticsOTOModel.metadata.scheduleExternalSystemDataExportPermissionLevel.name,
			hidden: true,
			tooltip: PSAFS.i18n.text.component.externalSystem.ExternalSystemDataExportStatisticsContainer.EXPORT_BUTTON,
			handler: function (button) {
				button.up('psafsExternalSystemDataExportStatisticsContainer').fireEvent('exportdata');
			}
		}),
		{
			xtype: 'container',
			action: 'externalSystemIconContainer',
			layout: {
				type: 'hbox',
				align: 'stretch'
			}
		}
	],

	/**
	 * @param {PSAFS.extsys.ExternalSystemDataExportStatisticsOTO} data
	 */
	updateExternalSystemDataExportStatistics: function (data) {
		let button = this.down('[action=' + PSAFS.modelGen.extsys.ExternalSystemDataExportStatisticsOTOModel.metadata.scheduleExternalSystemDataExportPermissionLevel.name + ']');
		button.setPermissionLevel(data.scheduleExternalSystemDataExportPermissionLevel);

		if (Ext.isEmpty(data.statisticsItemList)) {
			this.setHidden(true);
		} else {
			let externalSystemIconContainer = this.down('[action=externalSystemIconContainer]');
			externalSystemIconContainer.removeAll();

			let newFieldsList = [];
			data.statisticsItemList.forEach((item) => {
				let tooltip = '<b>' + item.exportType.text + '</b><br><br>';
				tooltip += '<table style="width:440px">';
				tooltip += '<tr><th style="text-align:left">' + PSAFS.i18n.text.component.externalSystem.ExternalSystemDataExportStatisticsContainer.MANDANT + '</th><th>' + PSAFS.i18n.text.component.externalSystem.ExternalSystemDataExportStatisticsContainer.LAST + '</th><th>' + PSAFS.i18n.text.component.externalSystem.ExternalSystemDataExportStatisticsContainer.FIRST + '</th><th>' + PSAFS.i18n.text.component.externalSystem.ExternalSystemDataExportStatisticsContainer.MARKED_FOR_EXPORT + '</th></tr>';
				item.externalSystemDataExportInfoList.forEach((info) => {
					tooltip += '<tr><td  style="text-align:left">' + info.mandant.text + '</td><td style="text-align:center">' + Ext.Date.format(Ext.Date.parse(info.lastExportPerformedAt, BC.utils.DateUtils.formats.SERVER, true), BC.utils.DateUtils.formats.DATE_TIME_WITHOUT_SECONDS) + '</td><td style="text-align:center">' + Ext.Date.format(Ext.Date.parse(info.firstExportPerformedAt, BC.utils.DateUtils.formats.SERVER, true), BC.utils.DateUtils.formats.DATE_TIME_WITHOUT_SECONDS) + '</td><td style="text-align:center">';
					if (info.exportRequired) {
						tooltip += '<i class="fa fa-check-circle"></i>';
					} else {
						tooltip += '<i class="fa fa-times-circle"></i>';
					}
					tooltip += '</td></tr>';
				});
				tooltip += '</table>';
				item.exportType.text = ''; //removes unwanted icon tooltip set by IconMapperPlugin

				let fieldStyle;
				if(item.exportRequired){
					fieldStyle = 'border: 1px solid black; background-color:green;';
				}else{
					fieldStyle = 'border: 1px solid #ccccce';
				}

				let newField = {
					style: fieldStyle,
					metadata: PSAFS.modelGen.extsys.ExternalSystemDataExportStatisticsItemOTOModel.metadata.exportType,
					value: item.exportType,
					tooltip: tooltip
				};
				Ext.apply(newField, this.getDisplayField());
				newFieldsList.push(newField);
			});
			externalSystemIconContainer.add(newFieldsList);
			this.setHidden(false);
		}

	}
});