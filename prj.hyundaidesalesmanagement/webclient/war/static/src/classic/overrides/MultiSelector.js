/**
 * MultiSelector override to support mandant styling
 *
 * @author vladislav.kostka
 * @since 30.01.2019
 */
Ext.define('HDSM.overrides.MultiSelector', {
	override: 'BC.component.multiselector.MultiSelector',

	resizable: false,
	search: {
		resizable: false
	},

	initComponent: function () {
		this.selectToolConfig = this.selectToolConfig || {};
		this.selectToolConfig.cls = 'hdsmMultiselectorBtn';

		this.callParent(arguments);

		const search = this.getSearch();
		search.cls = search.cls || '';
		search.cls = this.getMultiSelectorSearchUI() + ' ' + search.cls;

		// config override (see above) is not working
		search.resizable = false;

		this.addCls(this.getMultiSelectorUI())
	},

	getMultiSelectorSearchUI: function () {
		return 'multi-selector-search';
	},

	getMultiSelectorUI: function () {
		return 'multi-selector';
	}

});