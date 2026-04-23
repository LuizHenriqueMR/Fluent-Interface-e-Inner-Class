public final class Notebook {
    private final String processador;
    private final String memoriaRAM;
    private final String armazenamento;
    private final String placaDeVideo;
    private final String sistemaOperacional;

    private Notebook(Builder builder) {
        this.processador = builder.processador;
        this.memoriaRAM = builder.memoriaRAM;
        this.armazenamento = builder.armazenamento;
        this.placaDeVideo = builder.placaDeVideo;
        this.sistemaOperacional = builder.sistemaOperacional;
    }

    public String getProcessador() {
        return processador;
    }

    public String getMemoriaRAM() {
        return memoriaRAM;
    }

    public String getArmazenamento() {
        return armazenamento;
    }

    public String getPlacaDeVideo() {
        return placaDeVideo;
    }

    public String getSistemaOperacional() {
        return sistemaOperacional;
    }

    @Override
    public String toString() {
        return "Notebook configurado:\n" +
                "Processador: " + processador + "\n" +
                "Memória RAM: " + memoriaRAM + "\n" +
                "Armazenamento: " + armazenamento + "\n" +
                "Placa de Vídeo: " + placaDeVideo + "\n" +
                "Sistema Operacional: " + sistemaOperacional;
    }

    public static class Builder {
        private String processador;
        private String memoriaRAM;
        private String armazenamento;
        private String placaDeVideo;
        private String sistemaOperacional;

        public Builder comProcessador(String processador) {
            this.processador = processador;
            return this;
        }

        public Builder comMemoriaRAM(String memoriaRAM) {
            this.memoriaRAM = memoriaRAM;
            return this;
        }

        public Builder comArmazenamento(String armazenamento) {
            this.armazenamento = armazenamento;
            return this;
        }

        public Builder comPlacaDeVideo(String placaDeVideo) {
            this.placaDeVideo = placaDeVideo;
            return this;
        }

        public Builder comSistemaOperacional(String sistemaOperacional) {
            this.sistemaOperacional = sistemaOperacional;
            return this;
        }

        public Notebook build() {
            if (processador == null || processador.isBlank()) {
                throw new IllegalStateException("O processador deve ser informado.");
            }
            if (memoriaRAM == null || memoriaRAM.isBlank()) {
                throw new IllegalStateException("A memória RAM deve ser informada.");
            }
            if (armazenamento == null || armazenamento.isBlank()) {
                throw new IllegalStateException("O armazenamento deve ser informado.");
            }
            if (placaDeVideo == null || placaDeVideo.isBlank()) {
                throw new IllegalStateException("A placa de vídeo deve ser informada.");
            }
            if (sistemaOperacional == null || sistemaOperacional.isBlank()) {
                throw new IllegalStateException("O sistema operacional deve ser informado.");
            }
            return new Notebook(this);
        }
    }
}
