/**
 * This class has originated as a helper for the localization process. The `define` in here solves require issues for the various lang bundles.
 * First, the namespace of `i18n` gets stored into a local variable. The `define` overrides this namespace. Then the namespace gets restored.
 * Make sure you include all requested locale bundles in the `require` directive, starting with the `default` one!
 *
 * @author petr.darbujan
 * @since 30.06.2017
 */
HDSM._i18n = HDSM.i18n;

//noinspection MismatchedClassNameInspection,RequiresInspection
Ext.define('HDSM.i18n', {
	// The order is VERY important!
	// - Always make sure all generated files are required before any app components.
	// - The default localization bundle has to be required before any of those more specific.
	requires: [
		'HDSM.lang.default',
		'HDSM.lang.de',
		'BC.i18n.Localizator'
	]
});

HDSM.i18n = HDSM._i18n || {};
delete HDSM._i18n;

// LOCALIZATION SETUP
// It needs to be done after Ext is loaded but before components are processed.
BC.i18n.Localizator.addRootContext(HDSM.i18n);
// BC.Locale is rendered into the .jsp
//noinspection JSUnresolvedVariable, JSUnresolvedFunction
BC.i18n.Localizator.setLocale(BC.Locale);