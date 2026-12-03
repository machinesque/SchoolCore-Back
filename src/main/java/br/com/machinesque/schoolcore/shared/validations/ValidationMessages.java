package br.com.machinesque.schoolcore.shared.validations;

public final class ValidationMessages {

	private ValidationMessages() {
        // Impede a instanciação da classe.
    }

    // Person
    public static final String FIRST_NAME_REQUIRED =
            "O primeiro nome é obrigatório.";

    public static final String LAST_NAME_REQUIRED =
            "O sobrenome é obrigatório.";

    public static final String CPF_REQUIRED =
            "O CPF é obrigatório.";

    public static final String CPF_INVALID =
            "O CPF informado é inválido.";

    public static final String CPF_ALREADY_REGISTERED =
            "O CPF informado já está cadastrado.";

    public static final String BIRTH_DATE_REQUIRED =
            "A data de nascimento é obrigatória.";

    public static final String EMAIL_INVALID =
            "O e-mail informado é inválido.";

    //Phone
	public static final String PHONE_NUMBER_INVALID = 
			"O número de telefone deve conter entre 8 e 9 dígitos.";
	
	public static final String PHONE_NUMBER_REQUIRED =
	        "O número de telefone é obrigatório.";
	
}
