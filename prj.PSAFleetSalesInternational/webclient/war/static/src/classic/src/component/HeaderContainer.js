/**
 * PSAFS Header Container
 * - To have the same style for all headers in the application
 * - Typical usage: main-tab-header
 *
 * @author petr.darbujan
 * @since 30.10.2017
 */
Ext.define('PSAFS.component.HeaderContainer', {
	extend: 'Ext.container.Container',
	alias: 'widget.psafsHeaderContainer',

	mixins: ['BC.mixin.BindToRecordMixin'],

	cls: 'psafs-header-container ' + 'header-container-psa',
	height: 140,
	padding: '8'

});