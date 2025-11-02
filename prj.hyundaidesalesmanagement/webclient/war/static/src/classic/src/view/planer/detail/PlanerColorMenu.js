/**
 * planer color menu
 *
 * @author solan
 * @since 18-Feb-19
 */
Ext.define('HDSM.view.planer.detail.PlanerColorMenu', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.hdsmPlanerColorMenu',

	requires: [
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'BC.component.form.DisplayField',
		'HDSM.view.planer.detail.PlanerDetailTabController',
	],

	controller: 'hdsmPlanerDetailTabController',

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	cls: 'header-menu-detail-tab-color',

	items: [{
		defaults: {
			xtype: 'container',
			layout: 'hbox',
			margin: '0 10 0 0',
		},

		items: {
			listeners: {
				render: (headerColorsMenu) => {
					Ext.suspendLayouts();
					const getColor = headerColorsMenu.lookupController().getColor;
					const headerLeftColumns = [];
					const headerLeftText = [];
					const headerRightColumns = [];
					const headerRightText = [];
					const colors = headerColorsMenu.lookupViewModel().getData().eventColors;
					Object.keys(colors).forEach(key => {
						const item = colors[key];
						if (item.headerColumn === 1) {
							headerLeftColumns.push(getColor({}, item.value));
							headerLeftText.push({value: item.text})
						} else if (item.headerColumn === 2) {
							headerRightColumns.push(getColor({}, item.value));
							headerRightText.push({value: item.text})
						}
					});
					headerColorsMenu.add({
						xtype: 'container',
						items: headerLeftColumns
					});
					headerColorsMenu.add({
						defaults: {
							xtype: 'bcDisplayField',
							margin: '0 0 10 10',
							height: 20,
							excludeForm: true
						},
						flex: 1,
						items: headerLeftText
					});
					headerColorsMenu.add({
						xtype: 'container',
						items: headerRightColumns
					});
					headerColorsMenu.add({
						defaults: {
							xtype: 'bcDisplayField',
							margin: '0 0 10 10',
							height: 20,
							excludeForm: true
						},
						flex: 1,
						items: headerRightText
					});

					Ext.resumeLayouts();
				}
			}
		}
	}]
})
;
