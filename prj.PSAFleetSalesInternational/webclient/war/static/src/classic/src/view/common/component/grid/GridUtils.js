/**
 * PSAFS.view.common.component.grid.GridUtils
 *
 * @author Sreeraj Rajappan
 * @since 14-03-2018
 */
Ext.define('PSAFS.view.common.component.grid.GridUtils', {

	uses: [
		'Ext.tip.QuickTipManager'
	],

	singleton: true,


	/**
	 * This method helps to apply template data to template header and tooltip defined in the column
	 * configuration. For example: column header defined as '{month} in %' will be changed by applied
	 * data {month:'Jan'} to 'Jan in %'. It works automatically for tooltips as well.
	 *
	 * @param {Ext.grid.Panel} aGrid
	 * @param {Object} aTplData
	 */
	applyTplDataToGridHeaders: function (aGrid, aTplData) {
		// special handling of template texts, tooltips and menu items
		var headerCt = aGrid.headerCt;
		var colMenu;
		if (!Ext.isEmpty(headerCt.menu)) {
			var menuItem = headerCt.menu.child('#columnItem');
			if (menuItem) {
				colMenu = menuItem.menu;
			}
		}
		var cols = headerCt.getGridColumns();
		for (var idx = 0; idx < cols.length; idx++) {
			var col = cols[idx];
			if (col.isTpl) {
				// store temporary tpl text and tooltip
				if (!col._tplText) {
					col._tplText = col.text;
				}
				if (!col._tplTooltip) {
					col._tplTooltip = col.tooltip;
				}
				var newText = new Ext.XTemplate(col._tplText).apply(aTplData),
					newTooltip = new Ext.XTemplate(col._tplTooltip).apply(aTplData);

				// it might be useful to move this code to our "column impl"
				if (col.rendered && col.tooltip !== newTooltip) {
					var el = col.titleEl;
					if (!col.tooltip) {
						Ext.tip.QuickTipManager.register(Ext.apply({
								target: el.id
							},
							newTooltip));
					} else {
						var tooltipType = col.tooltipType === 'qtip' ? 'data-qtip' : 'title';
						el.dom.setAttribute(tooltipType, newTooltip);
					}
				}

				col.setText(newText);
				col.tooltip = newTooltip;

				// update menu
				if (colMenu) {
					var mItem = colMenu.child('[headerId=' + col.id + ']');
					if (mItem) {
						mItem.textEl.update(newText);
					}
				}
			}
		}
	},


	updateSummaryRow: function (grid, modifiedField, summaryField) {

		var records = grid.getStore().data.items,
			len = records.length,
			total = 0,
			i = 0,
			summaryRowIndex = undefined;

		for (; i < len; ++i) {
			if (records[i].get(summaryField)) {
				summaryRowIndex = i;
			} else {
				total += records[i].get(modifiedField);
			}
		}

		if (!summaryRowIndex) {
			return;
		}
		var summaryRow = records[summaryRowIndex];
		summaryRow.set(modifiedField, total);
		summaryRow.commit();
	}
});