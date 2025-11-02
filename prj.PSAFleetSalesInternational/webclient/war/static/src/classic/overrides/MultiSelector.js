/**
 * MultiSelector override to support mandant styling
 *
 * @author adam.dressler
 * @since 15.08.2018
 */
Ext.define('PSAFS.overrides.MultiSelector', {
	override: 'BC.component.multiselector.MultiSelector',

	resizable: false,
	search: {
		resizable: false
	},

	initComponent: function () {
		this.selectToolConfig = this.selectToolConfig || {};
		this.selectToolConfig.cls = 'psafsMultiselectorBtn';

		this.callParent(arguments);

		var search = this.getSearch();
		search.cls = search.cls || '';

		search.cls = 'multiSelector-search-psa' + ' ' + search.cls;

		this.addCls('multiSelector-psa')
	}

});