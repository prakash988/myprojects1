/**
 * TODO - add description
 *
 * @author adam.dressler
 * @since 21.01.2019
 */
Ext.define('SDSC.utils.gridUtils', {
	singleton: true,

	getNavigationCellIcon: function (config) {
		var navigationCell = {
			dataIndex: config.dataIndex,
			bind: {
				cls: '{record.favourite ? "cell-pressed" : "x-fal fa-heart"}'
			},
			width: 45,
			sortable: false,
			cell: {
				encodeHtml: false,
				cls: 'cell-with-icon',
				tools: {
					play: {
						// disabled: true,
						bind: {
							iconCls: config.iconClsBindDescriptor,
							cls: 'circle-icon-with-border ' + '{'+ config.isPressed +' ? "cell-pressed" : "cell-not-pressed"}',
						},
						align: 'center',
						handler: function (grid, context) {
							var r = context.record;
							if (config.gridEvent){
								grid.fireEvent(config.gridEvent, grid, r);
							}
						}
					}
				}
			},
			renderer: function () { // use renderer to hide value in cell
				return ''
			}
		};

		return navigationCell
	}
});