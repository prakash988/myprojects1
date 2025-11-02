/**
 * Skinable panel
 *
 * @author simon.kohout
 * @since 02.08.2017
 */
Ext.define('SDSC.component.common.SkinnablePanel', {
	extend: 'Ext.Container',
	alias: 'widget.sdscSkinnablePanel',

	mixins: ['SDSC.mixin.SkinMixin'],

	border: false,
	bodyStyle: 'background:transparent;'

});